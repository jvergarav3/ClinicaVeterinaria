package org.example.modelos;

import java.util.ArrayList;

public class Propietario {
    private int id;
    private String nombre;
    private String telefono;
    private ArrayList<Mascota> mascotas;

    public Propietario() {

    }

    public Propietario(int id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public Propietario(int id, String nombre, String telefono, ArrayList<Mascota> mascotas) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.mascotas = mascotas;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public ArrayList<Mascota> getMascotas() {
        return mascotas;
    }

    public void setMascotas(ArrayList<Mascota> mascotas) {
        this.mascotas = mascotas;
    }

    public void agregarMascota(Mascota mascota) {
        this.mascotas.add(mascota);
    }
}
