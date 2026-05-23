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

public class PersonelInventoryDto {


    private Long id;
    private String envanter;
    private LocalDate alisTarihi;
    private String teslimEdenPersonel;
    private LocalDate donusTarihi;
    private String teslimAlanPersonel;
}
