package com.example.lab2_20221576.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "mascota")
@Getter @Setter

public class Mascota {
    @Id
    private Integer id;
    private String nombre;
    private String especie;
    private String raza;
    private Integer edad;
    private String nombre_dueno;
    private String telefono;
    private Integer estado;
}
