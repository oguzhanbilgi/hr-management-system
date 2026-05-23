package com.jforce.hr.service;

import com.jforce.hr.dto.PersonelLogInfoDto;

import java.util.List;

public interface PersonelLogInfoService {
    PersonelLogInfoDto createPersonelLogInfo(PersonelLogInfoDto personelLogInfoDto);

    PersonelLogInfoDto getPersonelLogInfoById(Long personelLogInfoId);

    List<PersonelLogInfoDto> getAllPersonelLogInfos();

    PersonelLogInfoDto updatePersonelLogInfo(Long personelLogInfoId, PersonelLogInfoDto updatedPersonelLogInfoDto);

    void deletePersonelLogInfo(Long personelLogInfoId);
}
