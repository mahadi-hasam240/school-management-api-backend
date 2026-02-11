package com.business.tabligbd;

import com.business.tabligbd.auth.config.AppSecurityProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
public class TabligBdApplication {

    public static void main(String[] args) {
        SpringApplication.run(TabligBdApplication.class, args);
    }

}
