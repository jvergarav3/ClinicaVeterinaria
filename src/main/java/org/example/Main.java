package org.example;

import org.example.modelos.*;

import java.util.*;

public class Main {

    // -------------------------- Crear Mascotas --------------------------
    private static HashMap<Integer, ArrayList<Mascota>> createMascotas() {
        HashMap<Integer, ArrayList<Mascota>> mascotas = new HashMap<>();

        String[][] nombres = {
                {"Firulais","Max","Rocky"},
                {"Michi","Luna","Simba"},
                {"Piolin","Coco","Kiwi"},
                {"Nemo","Dory","Bubbles"},
                {"Thor","Zeus","Apolo"}
        };

        String[][] razas = {
                {"Labrador","Pastor Aleman","Bulldog"},
                {"Siames","Persa","Maine Coon"},
                {"Canario","Loro","Perico"},
                {"Pez Payaso","Cirujano Azul","Goldfish"},
                {"Husky","Doberman","Rottweiler"}
        };

        for(int i = 0; i < 5; i++) {
            ArrayList<Mascota> lista = new ArrayList<>();

            for(int j = 0; j < 3; j++) {
                Mascota m = new Mascota(i+1, nombres[i][j], razas[i][j]);
                lista.add(m);
            }

            mascotas.put(i+1, lista);
        }

        return mascotas;
    }

    // -------------------------- Crear Propietarios --------------------------
    private static HashMap<Integer, Propietario> createPropietarios(HashMap<Integer, ArrayList<Mascota>> mascotas) {
        HashMap<Integer, Propietario> propietarios = new HashMap<>();

        String[] nombres = {"Juan Perez", "Maria Gomez", "Carlos Ruiz", "Ana Torres", "Luis Martinez"};
        String[] telefonos = {"3001112233", "3012223344", "3023334455", "3034445566", "3045556677"};

        for(int i = 1; i <= 5; i++) {
            Propietario p = new Propietario(i, nombres[i-1], telefonos[i-1]);
            p.setMascotas(mascotas.get(i));

            for(Mascota m : mascotas.get(i)) {
                m.setPropietario(p);
            }

            propietarios.put(i, p);
        }

        return propietarios;
    }

    // -------------------------- Crear Veterinarios --------------------------
    private static HashMap<String, Veterinario> createVeterinarios() {
        HashMap<String, Veterinario> veterinarios = new HashMap<>();

        veterinarios.put("vet1", new Veterinario(1, "Dr. Lopez", "vet1", "123", "Cirugia"));
        veterinarios.put("vet2", new Veterinario(2, "Dra. Martinez", "vet2", "456", "Dermatologia"));
        veterinarios.put("vet3", new Veterinario(3, "Dr. Perez", "vet3", "789", "General"));

        return veterinarios;
    }

    // -------------------------- Login --------------------------
    private static Veterinario login(Scanner sc, HashMap<String, Veterinario> veterinarios) {
        System.out.println("-----------------------------------");
        System.out.println(" Inicio de Sesion");

        System.out.print("\nUsuario: ");
        String user = sc.nextLine();

        System.out.print("Contraseña: ");
        String pass = sc.nextLine();

        Veterinario v = veterinarios.get(user);
        if(v != null && v.getContrasenia().equals(pass)) {
            System.out.println("Login exitoso\n");
            return v;
        }

        System.out.println("Credenciales incorrectas\n");
        return null;
    }

    // ------------------------- Funcion para crear una nueva cosulta --------------------------------
    private static ArrayList<Consulta> createNewConsulta(Scanner sc, HashMap<Integer, Propietario> propietarios, ArrayList<Consulta> consultas, Veterinario vet) {

        System.out.println("\n=================================================");
        System.out.println("           CREAR NUEVA CONSULTA");
        System.out.println("=================================================");

        ArrayList<Propietario> listaProp = new ArrayList<>(propietarios.values());

        System.out.println("\n--- SELECCIONE UN PROPIETARIO ---");
        for(int i = 0; i < listaProp.size(); i++) {
            System.out.println((i+1) + ". " + listaProp.get(i).getNombre());
        }

        System.out.print("\nOpcion: ");
        int opProp = sc.nextInt();
        sc.nextLine();

        if(opProp < 1 || opProp > listaProp.size()) {
            System.out.println("\nOpcion invalida");
            return consultas;
        }

        Propietario p = listaProp.get(opProp - 1);

        System.out.println("\n-------------------------------------------------");
        System.out.println("Propietario seleccionado: " + p.getNombre());
        System.out.println("-------------------------------------------------");

        ArrayList<Mascota> listaMasc = p.getMascotas();

        System.out.println("\n--- SELECCIONE UNA MASCOTA ---");
        for(int i = 0; i < listaMasc.size(); i++) {
            System.out.println((i+1) + ". " + listaMasc.get(i).getNombre() +
                    " (" + listaMasc.get(i).getRaza() + ")");
        }

        System.out.print("\nOpcion: ");
        int opMasc = sc.nextInt();
        sc.nextLine();

        if(opMasc < 1 || opMasc > listaMasc.size()) {
            System.out.println("\nOpcion invalida");
            return consultas;
        }

        Mascota mascotaSeleccionada = listaMasc.get(opMasc - 1);

        System.out.println("\n-------------------------------------------------");
        System.out.println("Mascota seleccionada: " + mascotaSeleccionada.getNombre());
        System.out.println("-------------------------------------------------");

        System.out.print("\nDiagnostico: ");
        String diag = sc.nextLine();

        System.out.println("\n--- REGISTRO DE MEDICAMENTOS ---");


        System.out.print("Cantidad de medicamentos: ");
        int cant = sc.nextInt();
        sc.nextLine();

        int position = consultas.size() + 1;
        Consulta consulta = vet.realizarConsulta(position, "Hoy", diag, mascotaSeleccionada);

        for(int i = 0; i < cant; i++) {
            System.out.println("\nMedicamento #" + (i+1));

            System.out.print("Nombre: ");
            String nomMed = sc.nextLine();

            System.out.print("Dosis: ");
            String dosis = sc.nextLine();

            Medicamento medicamento = new Medicamento(i+1, nomMed, dosis);
            vet.recetar(consulta, medicamento);
        }

        consultas.add(consulta);

        System.out.println("\n=================================================");
        System.out.println("CONSULTA REGISTRADA EXITOSAMENTE");
        System.out.println("=================================================");
        return consultas;
    }

    // ------------------------- Funcion para obtener las consultas de un veterinario --------------------------------
    private static void getConsultas(ArrayList<Consulta> consultas) {
        System.out.println("\n=================================================");
        System.out.println("              LISTADO DE CONSULTAS");
        System.out.println("=================================================");

        if(consultas.isEmpty()) {
            System.out.println("\nNo hay consultas registradas.");
            return;
        }

        for(Consulta c2 : consultas) {
            System.out.println("\n-------------------------------------------------");
            System.out.println("Consulta ID: " + c2.getId());
            System.out.println("Fecha: " + c2.getFecha());
            System.out.println("Veterinario: " + c2.getVeterinario().getNombre());
            System.out.println("Mascota: " + c2.getMascota().getNombre());
            System.out.println("Diagnostico: " + c2.getDiagnostico());
            System.out.println("-------------------------------------------------");

            System.out.println("Medicamentos:");

            if(c2.getMedicamentos().isEmpty()) {
                System.out.println("  No se recetaron medicamentos.");
            } else {
                for(Medicamento m : c2.getMedicamentos()) {
                    System.out.println("  - " + m.getNombre() + " | Dosis: " + m.getDosis());
                }
            }
        }

        System.out.println("\n=================================================");
    }

    // -------------------------- Menu Principal --------------------------
    private static HashMap<Integer, ArrayList<Consulta>> mainMenu(Scanner sc, Veterinario vet, HashMap<Integer, Propietario> propietarios, HashMap<Integer, ArrayList<Consulta>> consultas) {
        ArrayList<Consulta> consultasPropias = consultas.get(vet.getId()) == null ? new ArrayList<>() : consultas.get(vet.getId());
        int opcion;

        do {
            System.out.println("\n---- MENU VETERINARIO ----");
            System.out.println("1. Ver propietarios y mascotas");
            System.out.println("2. Crear consulta");
            System.out.println("3. Ver consultas");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {

                case 1:
                    for(Propietario p : propietarios.values()) {
                        System.out.println("-------------------------------------------------");
                        System.out.println("Propietario: " + p.getNombre());

                        for(Mascota m : p.getMascotas()) {
                            System.out.println("  Mascota: " + m.getNombre() + " - " + m.getRaza());
                        }
                        System.out.println("-------------------------------------------------");
                    }
                    break;

                case 2:
                    consultasPropias = createNewConsulta(sc, propietarios, consultasPropias, vet);
                    consultas.put(vet.getId(), consultasPropias);
                    break;

                case 3:
                    getConsultas(consultasPropias);
                    break;

                case 4:
                    System.out.println("Cerrando Sesion...");
                    break;
            }

            System.out.println("Enter para continuar...");
            sc.nextLine();

        } while(opcion != 4);

        return consultas;
    }

    // -------------------------- MAIN --------------------------
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, ArrayList<Mascota>> mascotas = createMascotas();
        HashMap<Integer, Propietario> propietarios = createPropietarios(mascotas);
        HashMap<String, Veterinario> veterinarios = createVeterinarios();
        HashMap<Integer, ArrayList<Consulta>> consultas = new HashMap<>();

        System.out.println("--------------------------------------------------------------");
        System.out.println("Usuarios y contraseñas desiponibles para el inicio de sesion");
        System.out.println("--------------------------------------------------------------");
        for(Veterinario v : veterinarios.values()) {
            System.out.println("---------------------------------------------");
            System.out.println("Usuario: " + v.getUsuario());
            System.out.println("Contraseña: " + v.getContrasenia());
        }
        System.out.println("---------------------------------------------");
        System.out.println("Enter para continuar...");
        sc.nextLine();

        Veterinario vet = null;
        int op;
        do {
            System.out.println("--------------------------------------------------------------");
            System.out.println(" Bienvenido al Sistema de Gestion Clinica Veterinaria");
            System.out.println("--------------------------------------------------------------");
            System.out.println("-------------------------------------");
            System.out.println("1.- Iniciar Sesion");
            System.out.println("2.- Cerrar programa");
            System.out.println("-------------------------------------");
            System.out.print("Digite una opcion: "); op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    while(vet == null) {
                        vet = login(sc, veterinarios);
                    }
                    consultas = mainMenu(sc, vet, propietarios, consultas);
                    vet = null;
                    break;
                case 2:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Por favor ingrese una opcion valida...");
                    break;
            }

        } while(op != 2);
    }
}