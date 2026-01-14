package com.devbaktiyarov.tours_app.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devbaktiyarov.tours_app.service.QrService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.imageio.ImageIO;


@RestController
@RequestMapping("/v1/api/qr")
@Tag(name = "API QR", description = "Контроллер для генерации QR-кодов")
public class QrController {

    private final QrService qrService;
    private final String accountId;
    private final String name;

    public QrController(QrService qrService, @Value("${qr.mbank.accountId}") String accountId,
            @Value("${qr.mbank.name}") String name) {
        this.qrService = qrService;
        this.accountId = accountId;
        this.name = name;
    }

    @Operation(summary = "Генерация QR-кода для mbank", description = "Генерирует QR-код для mbank с указанным счётом и именем")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "QR-код успешно сгенерирован"),
        @ApiResponse(responseCode = "400", description = "Некорректные параметры запроса")
    })
    @GetMapping(value = "/mbank", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> getMbankQr(@RequestParam(required = false) BigDecimal amount) throws Exception {
        String qrData = qrService.generateMbankQrString(accountId, name, amount);
        BufferedImage image = qrService.generateQrImage(qrData, 250);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "png", baos);
        return ResponseEntity.ok(baos.toByteArray());
    }

}
