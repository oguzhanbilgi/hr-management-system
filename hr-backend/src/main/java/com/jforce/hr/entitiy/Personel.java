package com.jforce.hr.entitiy;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "personel")
public class Personel {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id;
    @Column(name = "ad")
    private String ad;
    @Column(name="soyad")
    private String soyad;
    @Column(name = "cinsiyet")
    private String cinsiyet;
    @Column(name = "tckn")
    private String tckn;
    @Column(name = "medeniDurumu")
    private String medeniDurumu;
    @Column(name = "sicilNumarasi")
    private Long sicilNumarasi;
    @Column(name = "mezuniyetDurumu")
    private String mezuniyetDurumu;
    @Column(name = "mevki")
    private String mevki;
    @Column(name = "gorev")
    private String gorev;
    @Column(name = "calisiyormu")
    private Boolean calisiyormu;
    @Column(name = "profilFoto")
    private byte[] profilFoto;
}
