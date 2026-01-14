package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.exception.FileStorageException;
import io.minio.*;
import io.minio.http.Method;
import jakarta.annotation.PostConstruct;
import java.io.InputStream;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

@Slf4j
@Service
public class ImageStorageServiceImpl implements ImageStorageService {

    private final MinioClient minioClient;

    @Value("${minio.bucket}")
    private String bucketName;

    @Value("${minio.url}")
    private String minioUrl;

    @Value("${minio.public-access:false}")
    private boolean publicAccess;

    public ImageStorageServiceImpl(MinioClient minioClient) {
        this.minioClient = minioClient;
    }

    @PostConstruct
    public void checkBucket() throws Exception {
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if (!found) {
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            log.info("Created new bucket '{}'", bucketName);
        }
    }

    @Override
    public String uploadFile(MultipartFile file) {
        try (InputStream inputStream = file.getInputStream()) {
            String filename = generateFileName(file.getOriginalFilename());

            PutObjectArgs args = PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(filename)
                    .stream(inputStream, file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build();
            
            minioClient.putObject(args);

            return filename; 

        } catch (Exception e) {
            log.error("Error occurred during file upload", e);
            throw new FileStorageException("Failed to upload file", e);
        }
    }

    @Override
    public String generatePresignedUrl(String fileName) {
        try {
            return minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                    .method(Method.GET)
                    .bucket(bucketName)
                    .object(fileName)
                    .expiry(7 * 24 * 60 * 60)
                    .build()
            );
        } catch (Exception e) {
            log.error("Error generating presigned URL", e);
            throw new FileStorageException("Failed to generate URL", e);
        }
    }

    private String generateFileName(String originalFilename) {
        String extension = "";

        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf('.')).replaceAll("[^a-zA-Z0-9.]", "");
        }

        return UUID.randomUUID().toString() + extension;
    }


    @Override
    public ResponseEntity<byte[]> getFileAsResponse(String fileName) {
        try (InputStream stream = minioClient.getObject(
                GetObjectArgs.builder()
                    .bucket(bucketName)
                    .object(fileName)
                    .build())) {

            byte[] data = stream.readAllBytes();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(getMediaType(fileName));
            return new ResponseEntity<>(data, headers, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Error downloading file from MinIO", e);
            throw new FileStorageException("Failed to download file", e);
        }
    }

    private MediaType getMediaType(String fileName) {
        if (fileName.endsWith(".png")) return MediaType.IMAGE_PNG;
        if (fileName.endsWith(".jpg") || fileName.endsWith(".jpeg")) return MediaType.IMAGE_JPEG;
        return MediaType.APPLICATION_OCTET_STREAM;
    }


    @Override
    public boolean deleteFile(String fileName) {
        try {
            minioClient.removeObject(RemoveObjectArgs.builder()
                    .bucket(bucketName)
                    .object(fileName)
                    .build());
            return true;        
        } catch (Exception e) {
            log.error("Error deleting file from MinIO", e);
            throw new FileStorageException("Failed to delete file", e);
        }
    }

}
