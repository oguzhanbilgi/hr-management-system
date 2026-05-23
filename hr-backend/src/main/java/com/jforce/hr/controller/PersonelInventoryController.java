package com.jforce.hr.controller;

import com.jforce.hr.dto.PersonelDto;
import com.jforce.hr.dto.PersonelInventoryDto;
import com.jforce.hr.entitiy.PersonelInventory;
import com.jforce.hr.service.PersonelInventoryService;
import com.jforce.hr.service.PersonelService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/personel-envanterleri")

public class PersonelInventoryController {

    private PersonelInventoryService personelInventoryService;

    //PersonelInventory Ekle REST API
    @PostMapping
    public ResponseEntity<PersonelInventoryDto> createPersonelInventory(@RequestBody PersonelInventoryDto personelInventoryDto) {
        PersonelInventoryDto savedPersonelInventory = personelInventoryService.createPersonelInventory(personelInventoryDto);
        return new ResponseEntity<>(savedPersonelInventory, HttpStatus.CREATED);
    }

    // PersonelInventory Get REST API
    @GetMapping("{id}")
    public ResponseEntity<PersonelInventoryDto> getPersonelInventoryById(@PathVariable("id") Long personelId) {
        PersonelInventoryDto personelInventoryDto = personelInventoryService.getPersonelInventoryById(personelId);
        return ResponseEntity.ok(personelInventoryDto);
    }

    // PersonelInventory Get All REST API
    @GetMapping
    public ResponseEntity<List<PersonelInventoryDto>> getAllPersonelInventories() {
        List<PersonelInventoryDto> personelInventories = personelInventoryService.getAllPersonelInventories();
        return ResponseEntity.ok(personelInventories);
    }


    // Personel Update REST API
    @PutMapping("{id}")
    public ResponseEntity<PersonelInventoryDto> updatePersonelInventory(@PathVariable("id") Long personelId, @RequestBody PersonelInventoryDto updatedPersonelInventoryDto) {
        PersonelInventoryDto updatedPersonelInventory = personelInventoryService.updatePersonelInventory(personelId, updatedPersonelInventoryDto);
        return ResponseEntity.ok(updatedPersonelInventory);
    }

    // Personel Delete REST API
    @DeleteMapping("{id}")
    public ResponseEntity<String> deletePersonelInventory(@PathVariable("id") Long personelId) {
        personelInventoryService.deletePersonelInventory(personelId);
        return ResponseEntity.ok("Personel deleted successfully!");
    }
}
