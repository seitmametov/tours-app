package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.TourPhoto;
import com.devbaktiyarov.tours_app.repository.TourRepository;
import com.devbaktiyarov.tours_app.repository.TourPhotoRepasitory;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.http.Method;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TourPhotoService {

    private final TourRepository tourRepository;
    private final TourPhotoRepasitory tourPhotoRepasitory;
    private final MinioClient minioClient;
    private final String BUCKET_NAME = "tours-images";

    public TourPhotoService(TourRepository tourRepository, TourPhotoRepasitory tourPhotoRepasitory, MinioClient minioClient) {
        this.tourRepository = tourRepository;
        this.tourPhotoRepasitory = tourPhotoRepasitory;
        this.minioClient = minioClient;
    }

    public List<String> uploadPhoto(Long tourId, MultipartFile[] files) throws Exception {
        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new RuntimeException("Tour not found"));

        List<String> uploadedObjectNames = new ArrayList<>();

        for (MultipartFile file : files) {
            String objectName = UUID.randomUUID() + "." + file.getOriginalFilename();

            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(BUCKET_NAME)
                            .object(objectName)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .contentType(file.getContentType())
                            .build()
            );

            TourPhoto photo = new TourPhoto();
            photo.setTour(tour);
            photo.setPhotoUrl(objectName);
            tourPhotoRepasitory.save(photo);

            uploadedObjectNames.add(objectName);
        }

        return uploadedObjectNames;
    }

    public List<String> getPresignedPhotoUrlsByTour(Long tourId) throws Exception {
        List<TourPhoto> photos = tourPhotoRepasitory.findByTourId(tourId);
        List<String> urls = new ArrayList<>();

        for (TourPhoto photo : photos) {
            String url = minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(BUCKET_NAME)
                            .object(photo.getPhotoUrl())
                            .expiry(720 * 60)
                            .build()
            );
            urls.add(url);
        }

        return urls;
    }
}

