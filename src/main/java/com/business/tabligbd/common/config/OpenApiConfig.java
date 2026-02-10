package com.business.tabligbd.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${server.port:8099}")
    private int serverPort;

    @Bean
    public OpenAPI tabligBdOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("TabligBD API")
                        .description("তাবলীগ বিডি ব্যাকএন্ড API সার্ভিস — মসজিদ, বিশ্ববিদ্যালয়, মাদ্রাসা, তাকাজা, পোস্ট, "
                                + "জামাত রোখ, খুরুজ, প্রশ্ন/মাসআলা, ইকমার্স (শপ), এবং সামানা ভাড়া ব্যবস্থাপনা।")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("TabligBD Team")
                                .email("support@tabligbd.com")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:" + serverPort)
                                .description("Local Development Server")
                ));
    }
}
