package com.jforce.hr.controller;


import com.jforce.hr.dto.PersonelDto;
import com.jforce.hr.service.PersonelService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/personeller")
public class PersonelController {

    private PersonelService personelService;

    //Personel Ekle REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @PostMapping
    public ResponseEntity<PersonelDto> createPersonel(@RequestBody PersonelDto personelDto) {
       PersonelDto savedPersonel = personelService.createPersonel(personelDto);
       return new ResponseEntity<>(savedPersonel, HttpStatus.CREATED);
    }


    //Personel Get REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @GetMapping("{id}")
    public  ResponseEntity<PersonelDto> getPersonelById(@PathVariable("id") Long personelId) {
        PersonelDto personelDto = personelService.getPersonelById(personelId);
        return ResponseEntity.ok(personelDto);
    }

    //Personel Get All Rest API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @GetMapping
    public ResponseEntity<List<PersonelDto>> getAllPersoneller() {
        List<PersonelDto> personeller = personelService.getAllPersoneller();
        return ResponseEntity.ok((personeller));
    }

    //Personel Update REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @PutMapping("{id}")
    public  ResponseEntity<PersonelDto> updatePersonel(@PathVariable("id") Long personelId, @RequestBody PersonelDto updatedPersonel) {
        PersonelDto personelDto = personelService.updatePersonel(personelId, updatedPersonel);
        return  ResponseEntity.ok(personelDto);
    }

    //Personel Delete REST API

    @PreAuthorize("hasAnyRole('ADMIN','IK')")
    @DeleteMapping("{id}")
    public  ResponseEntity<String> deletePersonel(@PathVariable("id") Long personelId) {
        personelService.deletePersonel(personelId);
        return ResponseEntity.ok("Personel deleted successfully!.");
    }
}
