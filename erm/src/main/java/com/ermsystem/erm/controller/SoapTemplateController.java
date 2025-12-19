package com.ermsystem.erm.controller;

import com.ermsystem.erm.service.SoapTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/templates")
@RequiredArgsConstructor
public class SoapTemplateController {
    private final SoapTemplateService svc;

    @GetMapping
    public ResponseEntity<Map<String,String>> listTemplates() {
        return ResponseEntity.ok(svc.getTemplates());
    }

    @GetMapping("/{name}")
    public ResponseEntity<String> get(@PathVariable String name) {
        return ResponseEntity.ok(svc.getTemplates().getOrDefault(name, ""));
    }
}
