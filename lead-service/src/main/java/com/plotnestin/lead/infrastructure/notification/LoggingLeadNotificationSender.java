
package com.plotnestin.lead.infrastructure.notification;

import com.plotnestin.lead.application.port.LeadNotificationSender;
import com.plotnestin.lead.domain.model.Lead;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingLeadNotificationSender implements LeadNotificationSender {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingLeadNotificationSender.class);

    @Override
    public void sendNewLeadNotification(Lead lead) {
        log.info(
                "New lead received: id={}, source={}, projectId={}",
                lead.id(),
                lead.source(),
                lead.projectId()
        );
    }
}
