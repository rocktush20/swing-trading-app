package com.Algo.TradingApp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Algo.TradingApp.auth.KiteAuth;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/kite")
public class KiteController {

    private final KiteAuth kiteAuth;

    public KiteController(KiteAuth kiteAuth) {
        this.kiteAuth = kiteAuth;
    }

    @GetMapping("/login/uri")
    public String getUri() {
        return kiteAuth.getLoginUri();
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> kiteLogin(@RequestBody String entity) {
        if(kiteAuth.logIn(entity)) {
            return new ResponseEntity<>("Logged In",HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Please enter a valid token",HttpStatus.BAD_REQUEST);
        }
    }
    
}
