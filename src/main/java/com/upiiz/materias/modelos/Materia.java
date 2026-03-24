package com.upiiz.materias.modelos;

public class Materia {
    private Long id;
    private String nombre;
    private float creditos;

    public Materia(float creditos, String nombre, Long id) {
        this.creditos = creditos;
        this.nombre = nombre;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getCreditos() {
        return creditos;
    }

    public void setCreditos(float creditos) {
        this.creditos = creditos;
    }
}
