package com.jforce.hr.service.imp;

import com.jforce.hr.dto.PersonelLogInfoDto;
import com.jforce.hr.entitiy.PersonelLogInfo;
import com.jforce.hr.exception.ResourceNotFoundException;
import com.jforce.hr.mapper.PersonelLogInfoMapper;
import com.jforce.hr.repository.PersonelLogInfoRepository;
import com.jforce.hr.service.PersonelLogInfoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PersonelLogInfoServiceImpl implements PersonelLogInfoService {

    private  PersonelLogInfoRepository personelLogInfoRepository;

    @Override
    public PersonelLogInfoDto createPersonelLogInfo(PersonelLogInfoDto personelLogInfoDto) {
        PersonelLogInfo personelLogInfo = PersonelLogInfoMapper.mapToPersonelLogInfo(personelLogInfoDto);
        PersonelLogInfo savedPersonelLogInfo = personelLogInfoRepository.save(personelLogInfo);
        return PersonelLogInfoMapper.mapToPersonelLogInfoDto(savedPersonelLogInfo);
    }

    @Override
    public PersonelLogInfoDto getPersonelLogInfoById(Long personelLogInfoId) {
        PersonelLogInfo personelLogInfo = personelLogInfoRepository.findById(personelLogInfoId)
                .orElseThrow(() -> new ResourceNotFoundException("Personel log info does not exist with given id : " + personelLogInfoId));
        return PersonelLogInfoMapper.mapToPersonelLogInfoDto(personelLogInfo);
    }

    @Override
    public List<PersonelLogInfoDto> getAllPersonelLogInfos() {
        List<PersonelLogInfo> personelLogInfos = personelLogInfoRepository.findAll();
        return personelLogInfos.stream()
                .map(PersonelLogInfoMapper::mapToPersonelLogInfoDto)
                .collect(Collectors.toList());
    }

    @Override
    public PersonelLogInfoDto updatePersonelLogInfo(Long personelLogInfoId, PersonelLogInfoDto updatedPersonelLogInfoDto) {
        PersonelLogInfo personelLogInfo = personelLogInfoRepository.findById(personelLogInfoId)
                .orElseThrow(() -> new ResourceNotFoundException("Personel log info does not exist with given id : " + personelLogInfoId));

        personelLogInfo.setPersonelId(updatedPersonelLogInfoDto.getPersonelId());
        personelLogInfo.setIseGirisTarihi(updatedPersonelLogInfoDto.getIseGirisTarihi());
        personelLogInfo.setIseBasladigiPozisyon(updatedPersonelLogInfoDto.getIseBasladigiPozisyon());
        personelLogInfo.setIseBasladigiUnvan(updatedPersonelLogInfoDto.getIseBasladigiUnvan());
        personelLogInfo.setIstenAyrilmaTarihi(updatedPersonelLogInfoDto.getIstenAyrilmaTarihi());
        personelLogInfo.setIstenAyrilmaNedeni(updatedPersonelLogInfoDto.getIstenAyrilmaNedeni());

        PersonelLogInfo updatedPersonelLogInfo = personelLogInfoRepository.save(personelLogInfo);
        return PersonelLogInfoMapper.mapToPersonelLogInfoDto(updatedPersonelLogInfo);
    }

    @Override
    public void deletePersonelLogInfo(Long personelLogInfoId) {
        PersonelLogInfo personelLogInfo = personelLogInfoRepository.findById(personelLogInfoId)
                .orElseThrow(() -> new ResourceNotFoundException("Personel log info does not exist with given id : " + personelLogInfoId));
        personelLogInfoRepository.deleteById(personelLogInfoId);
    }
}
