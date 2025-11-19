package com.mail.Notification_mail.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationMailService {

    private final JavaMailSender javaMailSender;

    public NotificationMailService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    @Async
    public void sendHtmlEmail(String to, String subject, String htmlContent){
        try{
            MimeMessage mimeMessageHelper = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessageHelper, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent,true);

//            helper.addInline("birthdayImage",new ClassPathResource("static/images/self.jpg"),"image/jpeg");
            javaMailSender.send(mimeMessageHelper);

        }catch (Exception e){
            throw new RuntimeException("Failed to send HTML email",e);
        }
    }
}
