package com.omnisphere.servicemeshadapter.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.servicemeshadapter.client.FrontendapiClient;
@RestController
@RequestMapping("/v2")
public class ServicemeshadapterController {
    private final FrontendapiClient frontendapiClient;
    public ServicemeshadapterController(String unusedParam, FrontendapiClient frontendapiClient) {
        this.frontendapiClient = frontendapiClient;
    }

    @GetMapping("/{id}")
    public String getServicemeshadapter(String unusedParam, @PathVariable String id) {
        String frontendapiData = frontendapiClient.fetchFrontendapi(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
