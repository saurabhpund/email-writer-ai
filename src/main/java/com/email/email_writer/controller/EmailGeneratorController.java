package com.email.email_writer.controller;

import com.email.email_writer.dto.EmailRequest;
import com.email.email_writer.service.EmailGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
@CrossOrigin("*")
public class EmailGeneratorController {

    private final EmailGeneratorService generatorService;

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest){
        String response = generatorService.generateEmailResponse(emailRequest);
        return ResponseEntity.ok(response);
    }


}
