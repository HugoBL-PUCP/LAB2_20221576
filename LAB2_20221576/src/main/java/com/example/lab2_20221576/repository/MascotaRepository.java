package com.example.lab2_20221576.repository;

import com.example.lab2_20221576.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

public interface MascotaRepository extends JpaRepository<Mascota,Integer>{
}
