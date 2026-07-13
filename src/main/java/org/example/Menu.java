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
// INSCRIBIR A ALUMNO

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
// AGERGAR UN NUEVO MAESTRO 0 EMPLEADO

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
// ACTUALIZAR EMPLEADO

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
// MOSTRAR MAESTROS

    private static void mostrarMaestros(){
        MaestroDAO maestroDAO = new MaestroDAO();
        ArrayList<Maestro> maestros = maestroDAO.cextraerMaestro();
        System.out.println("-------Lista de profesores-----");
        for(Maestro maestro : maestros){
            System.out.println(maestro);
        }
    }
    // ELIMINAR EMPLEADOS

    private static void eliminarEmpleado()throws IOException{
        System.out.println("\n----------Dar de baja a un Empleado----------");
        System.out.println("Numero de Empleado: ");
        int numEmpleado = Integer.parseInt(leer.readLine());
        MaestroDAO maestroDAO = new MaestroDAO();
        maestroDAO.eliminarEmpleado(numEmpleado);
    }
    // BUSCAR UN EMPLEADO
    private static void buscarEmpleado()throws IOException{
        System.out.println("-----------BUSCAR EMPLEADO-----------");
        System.out.println("Numero de Empleado: ");
        int numEmpleado = Integer.parseInt(leer.readLine());
        MaestroDAO maestroDAO = new MaestroDAO();
        Maestro maestro = maestroDAO.buscarMaestro(numEmpleado);


    }

    public static void menu() throws IOException {
        int salir = 0;
        while (salir != 11){
            System.out.println("----------Menu----------");
            System.out.println("1. Inscribir alumno");
            System.out.println("2. Mostrar Alumnos");
            System.out.println("3. Autualizar un Alumno");
            System.out.println("4. Dar de baja a un Alumno");
            System.out.println("5. Buscar Alumno");;
            System.out.println("6. Agregar Empleados");
            System.out.println("7. Actualizar Empleados");
            System.out.println("8. Mostrar Empleados");
            System.out.println("9. Eliminar Empleado");
            System.out.println("10. Buscar Empleado");
            System.out.println("11. Salir");
            System.out.print("Elije una Opcion: ");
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
                case 5: buscarAlumno();
                break;
                case 6: agregarMaestro();
                break;
                case 7:actualizarMaestro();
                break;
                case 8:mostrarMaestros();
                break;
                case 9: eliminarEmpleado();
                break;
                case 10: buscarEmpleado();
                break;
                case 11:
                    System.out.println("Saliendo.................");
                    break;
                default:
                    System.out.println("Obcion incorrecta");
                    break;
            }
        }

    }
}
