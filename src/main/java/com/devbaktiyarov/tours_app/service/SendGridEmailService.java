package com.devbaktiyarov.tours_app.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.devbaktiyarov.tours_app.entity.User;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import java.io.IOException;

@Service
public class SendGridEmailService implements EmailService {
    private final SendGrid sendGrid;

    @Value("${app.email.from}")
    private String fromEmail;

    @Value("${app.email.sender-name}")
    private String senderName;

    public SendGridEmailService(@Value("${sendgrid.api.key}") String apiKey) {
        this.sendGrid = new SendGrid(apiKey);
    }

    @Override
    public void sendVerificationEmail(User user, String siteURL) {
        String verifyURL = siteURL + "/v1/api/verify?code=" + user.getVerificationCode();

        String content = "Уважаемый(ая) " + user.getEmail() + ",<br>" +
                 "Пожалуйста, перейдите по ссылке ниже для подтверждения вашей регистрации:<br>" +
                 "<h3><a href=\"" + verifyURL + "\" target=\"_self\">ПОДТВЕРДИТЬ</a></h3>" +
                 "Спасибо,<br>Ваша компания.";

        Email from = new Email(fromEmail, senderName);
        Email to = new Email(user.getEmail());
        Content emailContent = new Content("text/html", content);
        Mail mail = new Mail(from, "Подтверждения вашей регистрации", to, emailContent);

        Request request = new Request();
        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());
            Response response = sendGrid.api(request);
            System.out.println("Email sent: " + response.getStatusCode());
        } catch (IOException ex) {
            throw new RuntimeException("Failed to send email", ex);
        }
    }

    @Override
    public void sendResetPasswordEmail(String email, String token, String siteURL) {
        // TODO Auto-generated method stub
        
    }

 

    
}
