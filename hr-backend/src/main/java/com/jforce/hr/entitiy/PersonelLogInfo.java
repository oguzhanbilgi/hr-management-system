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
@Table(name = "personel_log_info")
public class PersonelLogInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "personel_id")
    private Long personelId; // Personelin kimliği, ilişkilendirmek için

    @Column(name = "ise_giris_tarihi")
    private LocalDate iseGirisTarihi; // İşe giriş tarihi

    @Column(name = "ise_basladigi_pozisyon")
    private String iseBasladigiPozisyon; // İşe başladığı pozisyon

    @Column(name = "ise_basladigi_unvan")
    private String iseBasladigiUnvan; // İşe başladığı unvan

    @Column(name = "isten_ayrilma_tarihi")
    private LocalDate istenAyrilmaTarihi; // İşten ayrılma tarihi (varsa)

    @Column(name = "isten_ayrilma_nedeni")
    private String istenAyrilmaNedeni; // İşten ayrılma nedeni (varsa)
}