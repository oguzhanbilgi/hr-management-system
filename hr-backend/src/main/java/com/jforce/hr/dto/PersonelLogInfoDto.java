package com.jforce.hr.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonelLogInfoDto {

    private Long id;
    private Long personelId; // Personel ile ilişkilendirmek için ID
    private LocalDate iseGirisTarihi; // İşe giriş tarihi
    private String iseBasladigiPozisyon; // İşe başladığı pozisyon
    private String iseBasladigiUnvan; // İşe başladığı unvan
    private LocalDate istenAyrilmaTarihi; // İşten ayrılma tarihi (eğer varsa)
    private String istenAyrilmaNedeni; // İşten ayrılma nedeni (eğer varsa)
}