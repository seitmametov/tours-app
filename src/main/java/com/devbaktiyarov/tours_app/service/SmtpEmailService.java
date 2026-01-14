package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.entity.User;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Primary
@Service("smtpEmailService")
public class SmtpEmailService implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.email.from}")
    private String fromEmail;

    @Value("${app.email.sender-name}")
    private String senderName;

    public SmtpEmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendVerificationEmail(User user, String siteURL) {
        String verifyURL = siteURL + "/v1/api/verify?code=" + user.getVerificationCode();

        String subject = "Подтверждение вашей регистрации";

        String content = "Уважаемый(ая) " + user.getEmail() + ",<br>" +
                "Пожалуйста, перейдите по ссылке ниже для подтверждения вашей регистрации:<br>" +
                "<h3><a href=\"" + verifyURL + "\" target=\"_self\">ПОДТВЕРДИТЬ</a></h3>" +
                "Спасибо,<br>" + senderName;

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromEmail, senderName);
            helper.setTo(user.getEmail());
            helper.setSubject(subject);
            helper.setText(content, true);

            mailSender.send(message);
            System.out.println("Email sent to: " + user.getEmail());
        } catch (MessagingException | UnsupportedEncodingException e) {
            throw new RuntimeException("Failed to send email via SMTP", e);
        }
    }

    @Override
    public void sendResetPasswordEmail(String email, String token, String siteURL) {
        String resetURL = siteURL + "/v1/api/password-reset?token=" + token;

        String subject = "Сброс пароля";

        // String content = "Уважаемый(ая),<br>" +
        // "Пожалуйста, перейдите по ссылке ниже для сброса вашего пароля:<br>" +
        // "<h3><a href=\"" + resetURL + "\" target=\"_self\">СБРОСИТЬ ПАРОЛЬ</a></h3>"
        // +
        // "Спасибо,<br>" + senderName;

        String content = "Уважаемый(ая),<br><br>" +
                "Вы запросили сброс пароля. Вот ваш код для сброса:<br><br>" +
                "<h2>" + token + "</h2><br>" +
                "Введите этот код в форме сброса пароля на сайте.<br><br>" +
                "Если вы не запрашивали сброс, просто проигнорируйте это письмо.<br><br>" +
                "С уважением,<br>" + senderName;

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromEmail, senderName);
            helper.setTo(email);
            helper.setSubject(subject);
            helper.setText(content, true);

            mailSender.send(message);
        } catch (MessagingException | UnsupportedEncodingException e) {
            throw new RuntimeException("Failed to send reset password email via SMTP", e);
        }
    }

}
