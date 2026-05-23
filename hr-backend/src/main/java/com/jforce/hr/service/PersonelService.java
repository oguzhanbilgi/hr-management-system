package com.jforce.hr.service;

import com.jforce.hr.dto.PersonelDto;

import java.util.List;

public interface PersonelService {
    PersonelDto createPersonel(PersonelDto personelDto);

    PersonelDto getPersonelById(Long personelId);

    List<PersonelDto> getAllPersoneller();

    PersonelDto updatePersonel(Long personelId, PersonelDto updatedPeronel);

    void deletePersonel(Long personelId);

}
