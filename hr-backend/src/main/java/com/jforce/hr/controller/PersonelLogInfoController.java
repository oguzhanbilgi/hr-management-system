package com.jforce.hr.controller;

import com.jforce.hr.dto.PersonelLogInfoDto;
import com.jforce.hr.service.PersonelLogInfoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/personel_Log_Infos")
public class PersonelLogInfoController {

    private PersonelLogInfoService personelLogInfoService;

    // Personel Giriş Bilgileri Ekle REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @PostMapping
    public ResponseEntity<PersonelLogInfoDto> createPersonelLogInfo(@RequestBody PersonelLogInfoDto personelLogInfoDto) {
        PersonelLogInfoDto savedPersonelLogInfo = personelLogInfoService.createPersonelLogInfo(personelLogInfoDto);
        return new ResponseEntity<>(savedPersonelLogInfo, HttpStatus.CREATED);
    }

    // Personel Giriş Bilgileri Get REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @GetMapping("{id}")
    public ResponseEntity<PersonelLogInfoDto> getPersonelLogInfoById(@PathVariable("id") Long id) {
        PersonelLogInfoDto personelLogInfoDto = personelLogInfoService.getPersonelLogInfoById(id);
        return ResponseEntity.ok(personelLogInfoDto);
    }


    // Personel Giriş Bilgileri Get All REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @GetMapping
    public ResponseEntity<List<PersonelLogInfoDto>> getAllPersonelLogInfos() {
        List<PersonelLogInfoDto> personelLogInfos = personelLogInfoService.getAllPersonelLogInfos();
        return ResponseEntity.ok(personelLogInfos);
    }

    // Personel Giriş Bilgileri Update REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @PutMapping("{id}")
    public ResponseEntity<PersonelLogInfoDto> updatePersonelLogInfo(@PathVariable("id") Long id, @RequestBody PersonelLogInfoDto updatedPersonelLogInfo) {
        PersonelLogInfoDto personelLogInfoDto = personelLogInfoService.updatePersonelLogInfo(id, updatedPersonelLogInfo);
        return ResponseEntity.ok(personelLogInfoDto);
    }

    // Personel Giriş Bilgileri Delete REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @DeleteMapping("{id}")
    public ResponseEntity<String> deletePersonelLogInfo(@PathVariable("id") Long id) {
        personelLogInfoService.deletePersonelLogInfo(id);
        return ResponseEntity.ok("Personel log info deleted successfully!");
    }
}
