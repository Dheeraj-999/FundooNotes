package com.fundoo.notes.config;

import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

/*
 * Class Name  : MailConfig
 * Description : Builds the SMTP sender from environment-friendly properties so no
 *               credentials need to be committed to application.properties.
 */
@Configuration
public class MailConfig {

    private static final Logger logger = LoggerFactory.getLogger(MailConfig.class);

    @Bean
    public JavaMailSender javaMailSender(
            @Value("${app.mail.host:smtp.gmail.com}") String host,
            @Value("${app.mail.port:587}") int port,
            @Value("${app.mail.username:}") String username,
            @Value("${app.mail.password:}") String password) {

        if (username.isBlank() || password.isBlank()) {
            logger.warn(
                    "SMTP is NOT configured (app.mail.username/app.mail.password are empty). "
                            + "Password-reset OTP and reminder emails will fail. "
                            + "Set APP_MAIL_USERNAME/APP_MAIL_PASSWORD or add them to "
                            + "application-local.properties, then restart the backend.");
        } else {
            logger.info("SMTP configured for {} via {}:{}", username, host, port);
        }

        JavaMailSenderImpl sender = new JavaMailSenderImpl();
        sender.setHost(host);
        sender.setPort(port);
        sender.setUsername(username);
        sender.setPassword(password);
        sender.setDefaultEncoding("UTF-8");

        Properties properties = sender.getJavaMailProperties();
        properties.put("mail.transport.protocol", "smtp");
        properties.put("mail.smtp.auth", String.valueOf(!username.isBlank()));
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.starttls.required", "true");
        properties.put("mail.smtp.connectiontimeout", "5000");
        properties.put("mail.smtp.timeout", "5000");
        properties.put("mail.smtp.writetimeout", "5000");

        return sender;
    }
}
