package com.cure.global.consultant.service;

import com.cure.global.consultant.config.WhatsAppConfig;
import com.cure.global.consultant.entity.Query;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class WhatsAppService {

    private final WhatsAppConfig whatsAppConfig;

    public void sendQueryNotification(Query query) {
        try {
            String messageBody = String.format(
                "*New Query Received*\n\n" +
                "*Name:* %s\n" +
                "*Email:* %s\n" +
                "*Phone:* %s\n" +
                "*Preferred Contact Method:* %s\n\n" +
                "*Query:*\n%s",
                query.getName(),
                query.getEmail(),
                query.getPhoneNumber(),
                query.getPreferredContactMethod(),
                query.getQuery()
            );

            Message.creator(
                new PhoneNumber("whatsapp:" + query.getPhoneNumber()),
                new PhoneNumber("whatsapp:" + whatsAppConfig.getWhatsappNumber()),
                messageBody
            ).create();

            log.info("WhatsApp notification sent for query ID: {}", query.getId());
        } catch (Exception e) {
            log.error("Failed to send WhatsApp notification for query ID: " + query.getId(), e);
            throw new RuntimeException("Failed to send WhatsApp notification: " + e.getMessage(), e);
        }
    }
}
