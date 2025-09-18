package denchik.notification.service;

import denchik.notification.model.Mail;

public interface EmailService {
    void send(Mail mail);

}
