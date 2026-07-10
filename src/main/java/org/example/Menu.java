package org.example;

import org.example.dao.AlumnoDAO;
import org.example.dao.MaestroDAO;
import org.example.modelo.Alumno;
import org.example.modelo.Maestro;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public  class Menu {
    static AlumnoDAO alumnoDAO = new AlumnoDAO();
    static Alumno alumno = new Alumno();

    static MaestroDAO maestroDAO = new MaestroDAO();
    static Maestro maestro = new Maestro();

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    private static void inscribir()throws IOException {
        System.out.print("Numero de Expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.print("Curp: ");
        alumno.setCurp(leer.readLine());
        System.out.print("Grupo: ");
        alumno.setGrupo(leer.readLine());
        System.out.print("Promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.incribirAlumno(alumno);

    }
    private static void mostrar(){
        ArrayList<Alumno> alumnos = alumnoDAO.cextraerAlumno();
        System.out.println("---------------LISTA DE ALUMNOS----------");
        for (Alumno alumno : alumnos){
            System.out.println(alumno);
        }

    }

    private static void actualizar() throws IOException{
        System.out.println("Numero de expediente");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre");
        alumno.setNombre(leer.readLine());
        System.out.println("CURP: ");
        alumno.setCurp(leer.readLine());
        System.out.println("Grupo:");
        alumno.setGrupo(leer.readLine());
        System.out.println("Promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));
        alumnoDAO.actualizar(alumno);
    }
    private static void darBaja(){}
    private static void buscar(){}

    private static void agregarMaestro() throws IOException{
        System.out.println("Número de empleado: ");
        maestro.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        maestro.setNombre(leer.readLine());
        System.out.println("CURP: ");
        maestro.setCurp(leer.readLine());
        System.out.println("Puesto: ");
        maestro.setPuesto(leer.readLine());
        System.out.println("Sueldo: ");
        maestro.setSueldo(Double.parseDouble(leer.readLine()));

        maestroDAO.agreagrMaestro(maestro);
    }

    private static void actualizarMaestro() throws IOException {
        System.out.println("Número de empleado: ");
        maestro.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        maestro.setNombre(leer.readLine());
        System.out.println("CURP: ");
        maestro.setCurp(leer.readLine());
        System.out.println("Puesto: ");
        maestro.setPuesto(leer.readLine());
        System.out.println("Sueldo: ");
        maestro.setSueldo(Double.parseDouble(leer.readLine()));

        maestroDAO.actualizarMaestro(maestro);
    }

    private static void mostrarMaestros(){
        MaestroDAO maestroDAO = new MaestroDAO();
        ArrayList<Maestro> maestros = maestroDAO.cextraerMaestro();
        System.out.println("-------Lista de profesores-----");
        for(Maestro maestro : maestros){
            System.out.println(maestro);
        }
    }
    public static void menu() throws IOException {
        int salir = 0;
        while (salir != 9){
            System.out.println("----------Menu----------");
            System.out.println("1. Inscribir alumno");
            System.out.println("2. Mostrar Alumnos");
            System.out.println("3. Autualizar un Alumno");
            System.out.println("4. Dar de baja a un Alumno");
            System.out.println("5. Buscar Alumno");;
            System.out.println("6. Agregar maestro");
            System.out.println("7. Actualizar maestro");
            System.out.println("8. Mostrar maestros");
            System.out.println("9. Salir");
            System.out.println("Elije una Opcion: ");
            salir = Integer.parseInt(leer.readLine());

            switch ((salir)){
                case 1: inscribir();
                break;
                case 2: mostrar();
                break;
                case 3: actualizar();
                break;
                case 4: darBaja();
                break;
                case 5: buscar();
                break;
                case 6: agregarMaestro();

                break;
                case 7:actualizarMaestro();

                break;
                case 8:mostrarMaestros();
                break;
                case 9:
                    System.out.println("Saliendo.................");
                    break;
                default:
                    System.out.println("Obcion incorrecta");
                    break;
            }
        }

    }
}
