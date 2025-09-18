package denchik.notification.service.impl;

import denchik.notification.model.Mail;
import denchik.notification.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Autowired
    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void send(Mail mail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(mail.getTo());
        message.setSubject(mail.getActivity() + " пользователь " + mail.getUsername());
        message.setText(mail.getActivity() + " пользователь с именем - " + mail.getUsername() + ", паролем - " + mail.getPassword() + " и почтой - " + mail.getEmail() + ".");
        mailSender.send(message);
    }
}
