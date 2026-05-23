package com.jforce.hr.controller;

import com.jforce.hr.dto.EnvanterDto;
import com.jforce.hr.service.EnvanterService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/envanterler")

public class EnvanterController {

    private EnvanterService envanterService;

    //Envanter Ekle REST API

    @PreAuthorize("hasAnyRole('ADMIN','INVENTORY')")
    @PostMapping
    public ResponseEntity<EnvanterDto> createEnvanter(@RequestBody EnvanterDto envanterDto) {
        EnvanterDto savedEnvanter = envanterService.createEnvanter(envanterDto);
        return new ResponseEntity<>(savedEnvanter, HttpStatus.CREATED);
    }


    //Envanter Get REST API

    @PreAuthorize("hasAnyRole('ADMIN','INVENTORY')")
    @GetMapping("{id}")
    public ResponseEntity<EnvanterDto> getEnvanterById(@PathVariable("id") Long envanterId) {
        EnvanterDto envanterDto = envanterService.getEnvanterById(envanterId);
        return ResponseEntity.ok(envanterDto);
    }

    // Envanter Get All REST API

    @PreAuthorize("hasAnyRole('ADMIN','INVENTORY')")
    @GetMapping
    public ResponseEntity<List<EnvanterDto>> getAllEnvanterler() {
        List<EnvanterDto> envanterler = envanterService.getAllEnvanterler();
        return ResponseEntity.ok(envanterler);
    }

    // Envanter Update REST API

    @PreAuthorize("hasAnyRole('ADMIN','INVENTORY')")
    @PutMapping("{id}")
    public ResponseEntity<EnvanterDto> updateEnvanter(@PathVariable("id") Long envanterId, @RequestBody EnvanterDto updatedEnvanter) {
        EnvanterDto envanterDto = envanterService.updateEnvanter(envanterId, updatedEnvanter);
        return ResponseEntity.ok(envanterDto);
    }

    // Envanter Delete REST API

    @PreAuthorize("hasAnyRole('ADMIN','INVENTORY')")
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEnvanter(@PathVariable("id") Long envanterId) {
        envanterService.deleteEnvanter(envanterId);
        return ResponseEntity.ok("Envanter deleted successfully!");
    }
}
