package com.jforce.hr.mapper;

import com.jforce.hr.dto.PersonelLogInfoDto;
import com.jforce.hr.entitiy.PersonelLogInfo;

public class PersonelLogInfoMapper {

    public static PersonelLogInfoDto mapToPersonelLogInfoDto(PersonelLogInfo personelLogInfo) {
        return new PersonelLogInfoDto(
                personelLogInfo.getId(),
                personelLogInfo.getPersonelId(),
                personelLogInfo.getIseGirisTarihi(),
                personelLogInfo.getIseBasladigiPozisyon(),
                personelLogInfo.getIseBasladigiUnvan(),
                personelLogInfo.getIstenAyrilmaTarihi(),
                personelLogInfo.getIstenAyrilmaNedeni()
        );
    }

    public static PersonelLogInfo mapToPersonelLogInfo(PersonelLogInfoDto personelLogInfoDto) {
        return new PersonelLogInfo(
                personelLogInfoDto.getId(),
                personelLogInfoDto.getPersonelId(),
                personelLogInfoDto.getIseGirisTarihi(),
                personelLogInfoDto.getIseBasladigiPozisyon(),
                personelLogInfoDto.getIseBasladigiUnvan(),
                personelLogInfoDto.getIstenAyrilmaTarihi(),
                personelLogInfoDto.getIstenAyrilmaNedeni()
        );
    }
}