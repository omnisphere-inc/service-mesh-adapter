package com.omnisphere.servicemeshadapter.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.servicemeshadapter.client.FrontendapiClient;
@RestController
@RequestMapping("/servicemeshadapter")
public class ServicemeshadapterController {
    private final FrontendapiClient frontendapiClient;
    public ServicemeshadapterController(FrontendapiClient frontendapiClient) {
        this.frontendapiClient = frontendapiClient;
    }

    @GetMapping("/{id}")
    public String getServicemeshadapter(@PathVariable String id) {
        String frontendapiData = frontendapiClient.fetchFrontendapi(id);        return "service-mesh-adapter data for ID: " + id;
    }
}
