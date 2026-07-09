package com.kiran.SFConnection.controller;

import com.kiran.SFConnection.service.SalesforceOAuthCallbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/oauth")
@RequiredArgsConstructor
public class SalesforceOAuthCallbackController {

    private final SalesforceOAuthCallbackService callbackService;

    @GetMapping("/callback")
    public ResponseEntity<Void> handleCallback(@RequestParam("code") String code,
                                         @RequestParam("state") String orgName) {

        callbackService.completeRegistration(code, orgName);

        return ResponseEntity.status(302)
                .header(HttpHeaders.LOCATION, "http://localhost:4200/")
                .build();
    }
}