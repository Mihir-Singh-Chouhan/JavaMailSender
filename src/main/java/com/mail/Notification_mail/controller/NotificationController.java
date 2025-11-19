package com.mail.Notification_mail.controller;

import com.mail.Notification_mail.service.NotificationMailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Base64;

@RestController
@RequestMapping("/v1/notification")
public class NotificationController {

    private final NotificationMailService notificationMailService;

    public NotificationController(NotificationMailService notificationMailService) {
        this.notificationMailService = notificationMailService;
    }

    @GetMapping
    public String sendHtmlEmail(){
        String html = """
<div style="font-family: Arial; padding: 20px;">

    <img src="https://media.licdn.com/dms/image/v2/D4D03AQF_Cw4PQChWaA/profile-displayphoto-shrink_200_200/profile-displayphoto-shrink_200_200/0/1711897855408?e=2147483647&v=beta&t=6RFy8bnOlnZbw0mckzEq0hIQZSQI8uFqn6iYa7oqpZs" style="width:150px; border-radius:8px; margin-bottom:20px;"/>
                
    <h2 style="color: #4CAF50;">Thank you for sending your birthday wishes to Mihir!</h2>

    <p>We appreciate your kind thoughts and heartfelt message.</p>

    <p><b>Your wishes truly made the day special!</b></p>

    <br>

    <a href="https://in.linkedin.com/in/mihir-singh-chouhan"
       style="padding: 10px 20px; background-color: #4CAF50;
              color: white; text-decoration: none; border-radius: 4px;">
        Visit Dashboard
    </a>

</div>
""";

        notificationMailService.sendHtmlEmail("mschouhan6855@gmail.com","Birthday Wishes",html);
        return "HTML send successfully!";
    };


}
