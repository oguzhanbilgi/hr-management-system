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
@Table(name = "personel_envanter_bilgileri")
public class PersonelInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "envanter")
    private String envanter;  // Personelin aldığı envanterin adı veya tanımı

    @Column(name = "alis_tarihi")
    private LocalDate alisTarihi;  // Personelin envanteri aldığı tarih

    @Column(name = "teslim_eden_personel")
    private String teslimEdenPersonel;  // Teslim eden personelin adı

    @Column(name = "donus_tarihi")
    private LocalDate donusTarihi;  // Envanterin geri döndüğü tarih (boş olabilir)

    @Column(name = "teslim_alan_personel")
    private String teslimAlanPersonel;  // Teslim alan personelin adı
}

