package com.business.tabligbd.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeResource {

    public String home() {
        return "Welcome to TabligBD API";
    }
}
