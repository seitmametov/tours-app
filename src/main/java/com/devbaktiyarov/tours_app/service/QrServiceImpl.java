package com.devbaktiyarov.tours_app.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

import java.awt.image.BufferedImage;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import org.springframework.stereotype.Service;

@Service
public class QrServiceImpl implements QrService {

    @Override
    public String generateMbankQrString(String accountId, String name, BigDecimal amount) {
        String version = "000201";
        String pointOfInitiation = "010211";

        String tag00 = "0012c2c.mbank.kg";
        String tag01 = "0102" + "02";
        String tag10 = "1012" + accountId;
        String tag13 = "1302" + "12";
        String tag52 = "5204" + "9999";

        String merchantData = tag00 + tag01 + tag10 + tag13 + tag52;
        String merchantTag = "32" + String.format("%02d", merchantData.length()) + merchantData;

        String currencyTag = "5303417"; 
        String nameTag = "59" + String.format("%02d", name.length()) + name;

        String amountTag = "";
        if (amount != null) {
            BigDecimal scaled = amount.setScale(2, RoundingMode.HALF_UP).multiply(new BigDecimal(100));
            String amountStr = scaled.toBigInteger().toString();
            amountTag = "54" + String.format("%02d", amountStr.length()) + amountStr;
        }

        String base = version + pointOfInitiation + merchantTag + currencyTag + amountTag + nameTag + "6304";
        String crc = calculateCRC16(base);
        return "https://app.mbank.kg/qr/#" + base + crc;
    }

    private String calculateCRC16(String input) {
        byte[] bytes = input.getBytes(StandardCharsets.UTF_8);
        int crc = 0xFFFF;

        for (byte b : bytes) {
            crc ^= (b & 0xFF) << 8;
            for (int i = 0; i < 8; i++) {
                if ((crc & 0x8000) != 0) {
                    crc = (crc << 1) ^ 0x1021;
                } else {
                    crc <<= 1;
                }
                crc &= 0xFFFF;
            }
        }
        return String.format("%04X", crc).toUpperCase();
    }

    public BufferedImage generateQrImage(String content, int size) throws WriterException {
        BitMatrix matrix = new MultiFormatWriter()
                .encode(content, BarcodeFormat.QR_CODE, size, size);
        return MatrixToImageWriter.toBufferedImage(matrix);
    }

}
