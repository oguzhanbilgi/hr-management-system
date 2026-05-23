package com.jforce.hr.mapper;

import com.jforce.hr.dto.PersonelDto;
import com.jforce.hr.entitiy.Personel;

public class PersonelMapper {


    public static PersonelDto mapToPersonelDto(Personel personel) {
        return new PersonelDto(
                personel.getId(),
                personel.getAd(),
                personel.getSoyad(),
                personel.getCinsiyet(),
                personel.getTckn(),
                personel.getMedeniDurumu(),
                personel.getSicilNumarasi(),
                personel.getMezuniyetDurumu(),
                personel.getMevki(),
                personel.getGorev(),
                personel.getCalisiyormu(),
                personel.getProfilFoto()
        );
    }

    public static Personel mapToPersonel(PersonelDto personelDto) {
        return new Personel(
                personelDto.getId(),
                personelDto.getAd(),
                personelDto.getSoyad(),
                personelDto.getCinsiyet(),
                personelDto.getTckn(),
                personelDto.getMedeniDurumu(),
                personelDto.getSicilNumarasi(),
                personelDto.getMezuniyetDurumu(),
                personelDto.getMevki(),
                personelDto.getGorev(),
                personelDto.getCalisiyormu(),
                personelDto.getProfilFoto()
        );

    }
}
