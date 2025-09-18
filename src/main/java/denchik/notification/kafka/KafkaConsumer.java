package denchik.notification.kafka;

import denchik.notification.model.Mail;
import denchik.notification.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private final EmailService emailService;

    @Autowired
    public KafkaConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "adminsEmail", groupId = "my_consumer")
    public void listen(Mail mail) {
        emailService.send(mail);
    }
}
