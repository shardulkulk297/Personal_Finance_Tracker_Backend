package com.app.pft.controller;

import com.app.pft.entity.Financer;
import com.app.pft.service.FinancerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FinancerController {

    @Autowired
    private FinancerService financerService;

    @PostMapping("/api/financer/add")
    public ResponseEntity<?> addFinancer(@RequestBody Financer financer){
        return ResponseEntity.status(HttpStatus.CREATED).body(financerService.addFinancer(financer));
    }




}
