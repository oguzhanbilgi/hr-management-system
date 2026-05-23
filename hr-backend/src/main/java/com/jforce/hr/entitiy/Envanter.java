package com.jforce.hr.entitiy;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "envanter")
public class Envanter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tip")
    private String tip;  // Örnek değerler: "mouse", "bilgisayar", "disk", "araba"

    @Column(name = "envanter_giris_tarihi")
    private LocalDate envanterGirisTarihi;

    @Column(name = "marka")
    private String marka;

    @Column(name = "model")
    private String model;

    @Column(name = "seri_numarasi")
    private String seriNumarasi;

    @Column(name = "status")
    private String status;  // Örnek değerler: "personelde", "ofiste", "depoda"
}
