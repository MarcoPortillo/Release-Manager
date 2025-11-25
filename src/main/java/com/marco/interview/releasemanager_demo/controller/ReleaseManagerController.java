package com.marco.interview.releasemanager_demo.controller;

import com.marco.interview.releasemanager_demo.dto.DeployRequest;
import com.marco.interview.releasemanager_demo.dto.ServiceVersionDTO;
import com.marco.interview.releasemanager_demo.service.ReleaseManagerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ReleaseManagerController {

    private final ReleaseManagerService service;

    public ReleaseManagerController(ReleaseManagerService service) {
        this.service = service;
    }

    @PostMapping("/deploy")
    public Long deploy(@RequestBody DeployRequest req) {
        return service.handleDeploy(req.serviceName(), req.serviceVersionNumber());
    }

    @GetMapping("/services")
    public List<ServiceVersionDTO> getServices(@RequestParam Long systemVersion) {
        return service.getServicesForSystem(systemVersion);
    }
}
