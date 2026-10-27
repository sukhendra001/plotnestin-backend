
package com.plotnestin.lead.infrastructure.client;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.plotnestin.lead.infrastructure.client")
public class FeignClientsConfig {
}
