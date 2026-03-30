package org.example.modelos;

public class Mascota {
    private int id;
    private String nombre;
    private String raza;
    private Propietario propietario;

    public Mascota() {

    }

    public Mascota(int id, String nombre, String raza) {
        this.id = id;
        this.nombre = nombre;
        this.raza = raza;
    }

    public Mascota(int id, String nombre, String raza, Propietario propietario) {
        this.id = id;
        this.nombre = nombre;
        this.raza = raza;
        this.propietario = propietario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario p) {
        this.propietario = p;
    }
}
