package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.modelo.Alumno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuAlumnos {
    static AlumnoDAO alumnoDAO = new AlumnoDAO();
    static Alumno alumno = new Alumno();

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
    // MOSTAR ALUMNO
    private static void mostrar(){
        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumno();
        System.out.println("---------------LISTA DE ALUMNOS----------");
        for (Alumno alumno : alumnos){
            System.out.println(alumno);
        }

    }
    // ACTUALIZAR TABLA ALUMNOS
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
    // DAR DE VAJA A UN ALUMNO

    private static void darBaja()throws IOException{
        System.out.println("\n----------Dar de baja Alumno----------");
        System.out.println("Numero de expediente: ");
        int numExpediente = Integer.parseInt(leer.readLine());
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        alumnoDAO.darBaja(numExpediente);
    }
    // BUSCAR ALUMNO
    private static void buscarAlumno()throws IOException{
        System.out.println("----------BUSCAR ALUMNO----------");
        System.out.println("Numero de Expediente: ");
        int numExpediente = Integer.parseInt(leer.readLine());
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        Alumno alumno = alumnoDAO.buscarAlumno(numExpediente);
    }
    public static void menuAlumnos()throws IOException{
        int salir = 0;
        while (salir !=7){
            System.out.println("----------Menu Alumnos----------");
            System.out.println("1. Inscribir alumno");
            System.out.println("2. Mostrar Alumnos");
            System.out.println("3. Autualizar un Alumno");
            System.out.println("4. Dar de baja a un Alumno");
            System.out.println("5. Buscar Alumno");
            System.out.println("6. Salir");
            System.out.println("Elegir una opcion: ");
            salir = Integer.parseInt(leer.readLine());

            switch ((salir)) {
                case 1:
                    inscribir();
                    break;
                case 2:
                    mostrar();
                    break;
                case 3:
                    actualizar();
                    break;
                case 4:
                    darBaja();
                    break;
                case 5:
                    buscarAlumno();
                    break;
                case 6:
                    System.out.println("Saliendo....................................");
                    break;
                case 7:
                    System.out.println("Obcion no Valida");
            }

        }
    }

}
