package com.devbaktiyarov.tours_app.service;

import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.UUID;

@Service
public class FileStorageService {

    private final MinioClient minioClient;

    @Value("${minio.buckets.chat}")
    private String chatBucket;

    @Value("${minio.buckets.tours}")
    private String toursBucket;

    public FileStorageService(MinioClient minioClient) {
        this.minioClient = minioClient;
    }


    public String uploadToChat(MultipartFile file) throws Exception {
        return uploadFile(file, chatBucket);
    }

    public String uploadToTours(MultipartFile file) throws Exception {
        return uploadFile(file, toursBucket);
    }

    public String uploadFile(MultipartFile file, String bucket) throws Exception {
        String filename = UUID.randomUUID() + "-" + file.getOriginalFilename();
        InputStream inputStream = file.getInputStream();

        PutObjectArgs args = PutObjectArgs.builder()
                .bucket(bucket)
                .object(filename)
                .stream(inputStream, file.getSize(), -1)
                .contentType(file.getContentType())
                .build();

        minioClient.putObject(args);
        return filename;
    }

    public String getFileUrl(String bucket, String filename) {
        return String.format("/api/files/%s/%s", bucket, filename);
    }

    public byte[] download(String bucket, String filename) throws Exception {
        try (InputStream stream = minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(bucket)
                        .object(filename)
                        .build()
        )) {
            return stream.readAllBytes();
        }
    }
    private String extractFilenameFromUrl(String url) {
        if (url == null || url.isEmpty()) {
            throw new IllegalArgumentException("URL не может быть пустым");
        }
        return url.substring(url.lastIndexOf("/") + 1);
    }


    public void deleteFileFromUrl(String url) {
        try {
            // Извлекаем имя файла из URL
            String filename = extractFilenameFromUrl(url);

            // Выбираем нужный бакет (если нужно — можно добавить логику по выбору бакета)
            String bucketName = "chat-images"; // или вытащи из url, если там есть информация

            // Удаляем файл из MinIO
            minioClient.removeObject(RemoveObjectArgs.builder()
                    .bucket(bucketName)
                    .object(filename)
                    .build());


        } catch (Exception e) {
        }
    }
}


