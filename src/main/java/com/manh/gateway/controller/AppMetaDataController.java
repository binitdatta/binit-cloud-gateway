package com.manh.gateway.controller;

import com.manh.gateway.config.AppMetaDataProperties;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/appmetadata")
public class AppMetaDataController {

    private final AppMetaDataProperties appMetaDataProperties;

    public AppMetaDataController(AppMetaDataProperties appMetaDataProperties) {
        this.appMetaDataProperties = appMetaDataProperties;
    }

    @GetMapping(value = "/all")
    @Produces({ MediaType.APPLICATION_JSON })
    public Map<String, String> getAllAppMetaData() {
        appMetaDataProperties.getUiContextPath().keySet().forEach(System.out::println);
        return appMetaDataProperties.getUiContextPath();
    }
}
