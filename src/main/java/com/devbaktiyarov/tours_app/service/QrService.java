package com.devbaktiyarov.tours_app.service;

import com.google.zxing.WriterException;
import java.awt.image.BufferedImage;
import java.math.BigDecimal;

public interface QrService {
    String generateMbankQrString(String accountId, String name, BigDecimal amount);
    BufferedImage generateQrImage(String content, int size) throws WriterException;
}
