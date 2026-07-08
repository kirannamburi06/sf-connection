package com.kiran.SFConnection.controller;

import com.kiran.SFConnection.service.SalesforceOAuthCallbackService;
import lombok.RequiredArgsConstructor;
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
    public String handleCallback(@RequestParam("code") String code,
                                 @RequestParam("state") String orgName) {
        return callbackService.completeRegistration(code, orgName);
    }
}