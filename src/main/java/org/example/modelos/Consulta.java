package org.example.modelos;

import java.util.ArrayList;

public class Consulta {
    private int id;
    private String fecha;
    private String diagnostico;
    private Mascota mascota;
    private Veterinario veterinario;
    private ArrayList<Medicamento> medicamentos;

    public Consulta() {

    }

    public Consulta(int id, String fecha, String diagnostico, Mascota mascota, Veterinario veterinario, ArrayList<Medicamento> medicamentos) {
        this.id = id;
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.medicamentos = medicamentos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public ArrayList<Medicamento> getMedicamentos() {
        return medicamentos;
    }

    public void setMedicamentos(ArrayList<Medicamento> medicamentos) {
        this.medicamentos = medicamentos;
    }

    public void agregarMedicamento(Medicamento m) {
        this.medicamentos.add(m);
    }
}
