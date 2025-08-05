package org.example;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Estudiante extends PanacheEntity {
    public String nombre;
    public int edad;

    // Constructor vacío requerido por Jackson
    public Estudiante() {}
}


