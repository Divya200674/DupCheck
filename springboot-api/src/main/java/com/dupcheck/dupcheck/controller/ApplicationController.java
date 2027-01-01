
package com.dupcheck.dupcheck.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.dupcheck.dupcheck.service.ApplicationService;
import com.dupcheck.dupcheck.model.ApplicationRequest;
import com.dupcheck.dupcheck.model.ApplicationResponse;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    @PostMapping("/check")
    public ApplicationResponse checkApplication(
            @RequestBody ApplicationRequest request) {

        boolean added = service.addApplication(
                request.getEmail(),
                request.getInternshipId()
        );

        if (added) {
            return new ApplicationResponse(
                    "Application registered successfully. No duplicate found.",
                    false
            );
        }

        return new ApplicationResponse(
                "Duplicate application detected!",
                true
        );
    }
}
