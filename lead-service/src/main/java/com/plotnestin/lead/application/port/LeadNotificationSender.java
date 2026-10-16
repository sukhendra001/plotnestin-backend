
package com.plotnestin.lead.application.port;

import com.plotnestin.lead.domain.model.Lead;

public interface LeadNotificationSender {

    void sendNewLeadNotification(Lead lead);
}
