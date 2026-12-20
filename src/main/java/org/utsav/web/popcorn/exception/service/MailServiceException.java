package org.utsav.web.popcorn.exception.service;

import org.springframework.mail.MailException;

public class MailServiceException extends MailException {
    public MailServiceException(String message) {
        super(message);
    }

    public MailServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
