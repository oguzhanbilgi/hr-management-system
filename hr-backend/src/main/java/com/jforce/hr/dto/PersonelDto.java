package com.jforce.hr.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonelDto {


    private Long id;
    private String ad;
    private String soyad;
    private String cinsiyet;
    private String tckn;
    private String medeniDurumu;
    private Long sicilNumarasi;
    private String mezuniyetDurumu;
    private String mevki;
    private String gorev;
    private Boolean calisiyormu;
    private byte[] profilFoto;
}
