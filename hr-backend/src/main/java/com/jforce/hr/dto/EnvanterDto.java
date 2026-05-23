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
public class EnvanterDto {

    private Long id;
    private String tip;  // Örnek değerler: "mouse", "bilgisayar", "disk", "araba"
    private LocalDate envanterGirisTarihi;
    private String marka;
    private String model;
    private String seriNumarasi;
    private String status;  // Örnek değerler: "personelde", "ofiste", "depoda"
}
