package com.healthvia.platform.auth.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthEmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username:noreply@healthvia.com}")
    private String fromEmail;

    @Value("${app.frontend-url:https://healthviatech.website}")
    private String frontendUrl;

    public void sendPasswordResetEmail(String toEmail, String firstName, String resetToken) {
        String resetLink = frontendUrl + "/reset-password?token=" + resetToken;

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setFrom(fromEmail);
        mail.setSubject("HealthVia - Şifre Sıfırlama Talebi");
        mail.setText(
            "Merhaba " + (firstName != null ? firstName : "") + ",\n\n" +
            "Hesabınız için bir şifre sıfırlama talebi aldık. Şifrenizi sıfırlamak için aşağıdaki bağlantıya tıklayın:\n\n" +
            resetLink + "\n\n" +
            "Bu bağlantı 30 dakika içinde geçerliliğini yitirecektir.\n\n" +
            "Bu talebi siz oluşturmadıysanız bu e-postayı görmezden gelebilirsiniz.\n\n" +
            "HealthVia"
        );

        try {
            mailSender.send(mail);
            log.info("Password reset email sent to {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send password reset email to {}: {}", toEmail, e.getMessage(), e);
        }
    }
}
