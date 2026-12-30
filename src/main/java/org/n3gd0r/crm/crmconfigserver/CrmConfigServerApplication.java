package org.n3gd0r.crm.crmconfigserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class CrmConfigServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrmConfigServerApplication.class, args);
    }

}
