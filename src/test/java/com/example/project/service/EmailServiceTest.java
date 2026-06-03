```java
package com.example.project.service;

import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
    }

    @Test
    void sendHtmlEmail_SetsFromAddress() throws MessagingException {
        // Arrange
        String mailFrom = "example@example.com";
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setFrom(anyString())).thenReturn(helper);

        // Act
        emailService.sendHtmlEmail(new String[]{"to@example.com"}, null, null, "Subject", "HTML Content");

        // Assert
        assertThat(helper.getFrom()).isEqualTo(mailFrom);
    }

    @Test
    void sendHtmlEmail_SetsToRecipients() throws MessagingException {
        // Arrange
        String[] to = {"to1@example.com", "to2@example.com"};
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setTo(any())).thenReturn(helper);

        // Act
        emailService.sendHtmlEmail(to, null, null, "Subject", "HTML Content");

        // Assert
        assertThat(helper.getTo()).isEqualTo(to);
    }

    @Test
    void sendHtmlEmail_SetsCcRecipients() throws MessagingException {
        // Arrange
        String[] cc = {"cc1@example.com", "cc2@example.com"};
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setCc(any())).thenReturn(helper);

        // Act
        emailService.sendHtmlEmail(null, cc, null, "Subject", "HTML Content");

        // Assert
        assertThat(helper.getCc()).isEqualTo(cc);
    }

    @Test
    void sendHtmlEmail_SetsBccRecipients() throws MessagingException {
        // Arrange
        String[] bcc = {"bcc1@example.com", "bcc2@example.com"};
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setBcc(any())).thenReturn(helper);

        // Act
        emailService.sendHtmlEmail(null, null, bcc, "Subject", "HTML Content");

        // Assert
        assertThat(helper.getBcc()).isEqualTo(bcc);
    }

    @Test
    void sendHtmlEmail_SetsSubject() throws MessagingException {
        // Arrange
        String subject = "New Subject";
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setSubject(anyString())).thenReturn(helper);

        // Act
        emailService.sendHtmlEmail(null, null, null, subject, "HTML Content");

        // Assert
        assertThat(helper.getSubject()).isEqualTo(subject);
    }

    @Test
    void sendHtmlEmail_SetsHtmlContent() throws MessagingException {
        // Arrange
        String htmlContent = "New HTML Content";
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setText(anyString(), anyBoolean())).thenReturn(helper);

        // Act
        emailService.sendHtmlEmail(null, null, null, "Subject", htmlContent);

        // Assert
        assertThat(helper.getText()).isEqualTo(htmlContent);
    }

    @Test
    void sendHtmlEmail_ThrowsMessagingException() throws MessagingException {
        // Arrange
        when(mailSender.send(any())).thenThrow(MessagingException.class);

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(null, null, null, "Subject", "HTML Content"))
                .isInstanceOf(MessagingException.class);
    }
}
```