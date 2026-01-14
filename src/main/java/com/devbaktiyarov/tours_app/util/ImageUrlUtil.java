package com.devbaktiyarov.tours_app.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ImageUrlUtil {

    @Value("${file.base-url}")
    private String baseUrl;

    public String buildImageUrl(String imageName) {
        return imageName != null ? baseUrl + imageName : null;
    }
}

