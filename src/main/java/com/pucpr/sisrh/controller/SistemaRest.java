package com.pucpr.sisrh.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/sistema")
@CrossOrigin(origins = "*")
public class SistemaRest {

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        UUID uuid = UUID.randomUUID();
        return ResponseEntity.ok("pong: " + uuid);
    }

    @GetMapping("/datahora")
    public ResponseEntity<String> datahora() {
        String pattern = "dd/MM/yyyy - HH:mm:ss";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        String dataHora = simpleDateFormat.format(new Date());
        return ResponseEntity.ok(dataHora);
    }
}