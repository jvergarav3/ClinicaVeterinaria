package org.example.modelos;

public class Veterinario {
    private int id;
    private String nombre;
    private String usuario;
    private String contrasenia;
    private String especialidad;

    public Veterinario() {

    }

    public Veterinario(int id, String nombre, String usuario, String contrasenia, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        this.especialidad = especialidad;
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

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void realizarConsulta(Consulta c) {

    }

    public void recetar(Medicamento m) {

    }
}
