package com.example.lab2_20221576.repository;

import com.example.lab2_20221576.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota,Integer>{

    @Query(nativeQuery = true, value = "SELECT * FROM mascota")
    List<Mascota> findByOptimizedSearch();
}
