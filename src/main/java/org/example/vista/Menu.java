package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.dao.MaestroDAO;
import org.example.interfaces.Ensenable;
import org.example.interfaces.Ensenador;
import org.example.interfaces.Evaluable;
import org.example.interfaces.Evaluador;
import org.example.modelo.Alumno;
import org.example.modelo.Maestro;
import org.example.modelo.PersonaUT;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Menu {
    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    private static void Alumnos() throws IOException {
        MenuAlumnos.menuAlumnos();
    }

    private static void Empleados() throws IOException {
        MenuEmpleados.menuEmpleados();
    }

    private static void mostrarComunidadUniversitaria() {
        ArrayList<PersonaUT> comunidadUniversitaria = new ArrayList<>();
        comunidadUniversitaria.addAll(AlumnoDAO.extraerAlumno());
        comunidadUniversitaria.addAll(MaestroDAO.extraerMaestro());
        for(PersonaUT personaUT:comunidadUniversitaria){
            System.out.println(personaUT);

// POLIMORFISMO
            if(personaUT instanceof Ensenable){
                ((Ensenable)personaUT).aprender();
            }
            if(personaUT instanceof Evaluable){
                ((Evaluable)personaUT).recibirEvaluacion();
            }
            if(personaUT instanceof Ensenador){
                ((Ensenador)personaUT).ensenar();
            }
            if(personaUT instanceof Evaluador){
                ((Evaluador)personaUT).evaluar();
            }
            System.out.println("---------------------------------------------");
            System.out.println();
        }


    }

    public static void menu() throws IOException {
        int opcion = 0;
        while (opcion != 4) {
            System.out.println("----------Menu----------");
            System.out.println("1. Alumnos");
            System.out.println("2. Profesores ");
            System.out.println("3. Mostrar Comunidad Univercitaria");
            System.out.println("4. Salir");
            System.out.print("Elije una Opcion: ");
            opcion = Integer.parseInt(leer.readLine());

            switch ((opcion)) {
                case 1:
                    Alumnos();
                    break;
                case 2:
                    Empleados();
                    break;
                case 3:
                    mostrarComunidadUniversitaria();
                    break;
                case 4:
                    System.out.println("Saliendo.................");
                    break;
                default:
                    System.out.println("Obcion incorrecta");
                    break;
            }
        }

    }
}
