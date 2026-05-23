package com.jforce.hr.mapper;

import com.jforce.hr.dto.PersonelInventoryDto;
import com.jforce.hr.entitiy.PersonelInventory;

public class PersonelInventoryMapper {
    // PersonelInventory nesnesini PersonelInventoryDto'ya dönüştürür
    public static PersonelInventoryDto mapToDto(PersonelInventory personelInventory) {
        return new PersonelInventoryDto(
                personelInventory.getId(),
                personelInventory.getEnvanter(),
                personelInventory.getAlisTarihi(),
                personelInventory.getTeslimEdenPersonel(),
                personelInventory.getDonusTarihi(),
                personelInventory.getTeslimAlanPersonel()
        );
    }

    // PersonelInventoryDto nesnesini PersonelInventory'ye dönüştürür
    public static PersonelInventory mapToEntity(PersonelInventoryDto personelInventoryDto) {
        return new PersonelInventory(
                personelInventoryDto.getId(),
                personelInventoryDto.getEnvanter(),
                personelInventoryDto.getAlisTarihi(),
                personelInventoryDto.getTeslimEdenPersonel(),
                personelInventoryDto.getDonusTarihi(),
                personelInventoryDto.getTeslimAlanPersonel()
        );
    }
}
