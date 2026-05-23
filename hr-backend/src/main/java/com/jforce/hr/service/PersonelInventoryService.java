package com.jforce.hr.service;

import com.jforce.hr.dto.PersonelInventoryDto;

import java.util.List;

public interface PersonelInventoryService {

    PersonelInventoryDto createPersonelInventory(PersonelInventoryDto personelInventoryDto);

    PersonelInventoryDto getPersonelInventoryById(Long personelInventoryId);

    List<PersonelInventoryDto> getAllPersonelInventories();

    PersonelInventoryDto updatePersonelInventory(Long personelInventoryId, PersonelInventoryDto updatedPersonelInventoryDto);

    void deletePersonelInventory(Long personelInventoryId);
}
