package com.jforce.hr.service.imp;

import com.jforce.hr.dto.PersonelDto;
import com.jforce.hr.dto.PersonelInventoryDto;
import com.jforce.hr.entitiy.Personel;
import com.jforce.hr.entitiy.PersonelInventory;
import com.jforce.hr.exception.ResourceNotFoundException;
import com.jforce.hr.mapper.PersonelInventoryMapper;
import com.jforce.hr.mapper.PersonelMapper;
import com.jforce.hr.repository.PersonelInventoryRepository;
import com.jforce.hr.service.PersonelInventoryService;
import com.jforce.hr.service.PersonelService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PersonelInventoryImpl implements PersonelInventoryService {


    private PersonelInventoryRepository personelInventoryRepository;

    @Override
    public PersonelInventoryDto createPersonelInventory(PersonelInventoryDto personelInventoryDto) {
        PersonelInventory personelInventory = PersonelInventoryMapper.mapToEntity(personelInventoryDto);
        PersonelInventory savedPersonelInventory = personelInventoryRepository.save(personelInventory);
        return PersonelInventoryMapper.mapToDto(savedPersonelInventory);
    }

    @Override
    public PersonelInventoryDto getPersonelInventoryById(Long personelInventoryId) {
        PersonelInventory personelInventory = personelInventoryRepository.findById(personelInventoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Personel Inventory is not exist with given id : " + personelInventoryId));
        return PersonelInventoryMapper.mapToDto(personelInventory);
    }

    @Override
    public List<PersonelInventoryDto> getAllPersonelInventories() {
        List<PersonelInventory> personelInventories = (List<PersonelInventory>) personelInventoryRepository.findAll();
        return personelInventories.stream()
                .map(PersonelInventoryMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PersonelInventoryDto updatePersonelInventory(Long personelInventoryId, PersonelInventoryDto updatedPersonelInventoryDto) {
        PersonelInventory personelInventory = personelInventoryRepository.findById(personelInventoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Personel Inventory is not exist with given id : " + personelInventoryId));

        personelInventory.setEnvanter(updatedPersonelInventoryDto.getEnvanter());
        personelInventory.setAlisTarihi(updatedPersonelInventoryDto.getAlisTarihi());
        personelInventory.setTeslimEdenPersonel(updatedPersonelInventoryDto.getTeslimEdenPersonel());
        personelInventory.setDonusTarihi(updatedPersonelInventoryDto.getDonusTarihi());
        personelInventory.setTeslimAlanPersonel(updatedPersonelInventoryDto.getTeslimAlanPersonel());

        PersonelInventory updatedPersonelInventory = personelInventoryRepository.save(personelInventory);
        return PersonelInventoryMapper.mapToDto(updatedPersonelInventory);
    }

    @Override
    public void deletePersonelInventory(Long personelInventoryId) {
        PersonelInventory personelInventory = personelInventoryRepository.findById(personelInventoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Personel Inventory is not exist with given id : " + personelInventoryId));
        personelInventoryRepository.deleteById(personelInventoryId);
    }

}
