package com.jforce.hr.repository;

import com.jforce.hr.entitiy.Personel;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



public interface PersonelRepository extends JpaRepository<Personel,Long> {
}
