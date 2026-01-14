package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.exception.FileStorageException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface ImageStorageService {
    String uploadFile(MultipartFile file) throws FileStorageException;
    String generatePresignedUrl(String fileName);
    ResponseEntity<byte[]> getFileAsResponse(String fileName);
    boolean deleteFile(String fileName) throws FileStorageException;

}
