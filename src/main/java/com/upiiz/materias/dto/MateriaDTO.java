package com.upiiz.materias.dto;

//Date Transfers object
public class MateriaDTO {
    String nombre;
    float creditos;

    public MateriaDTO(String nombre, float creditos) {
        this.nombre = nombre;
        this.creditos = creditos;
    }

    public MateriaDTO(){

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
