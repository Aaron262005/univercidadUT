package org.example.vista;

import org.example.dao.MaestroDAO;
import org.example.modelo.Maestro;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuEmpleados {
    static MaestroDAO maestroDAO = new MaestroDAO();
    static Maestro maestro = new Maestro();

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    // AGERGAR UN NUEVO MAESTRO 0 EMPLEADO

    private static void agregarMaestro() throws IOException {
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
        ArrayList<Maestro> maestros = maestroDAO.extraerMaestro();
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
    public static void menuEmpleados() throws IOException {
        int salir = 0;
        while (salir != 6) {
            System.out.println("----------Menu Empleados----------");
            System.out.println("1. Agregar Empleados");
            System.out.println("2. Actualizar Empleados");
            System.out.println("3. Mostrar Empleados");
            System.out.println("4. Eliminar Empleado");
            System.out.println("5. Buscar Empleado");
            System.out.println("6. Salir");
            System.out.println("Eligue una Opcion: ");
            salir = Integer.parseInt(leer.readLine());

            switch ((salir)) {
                case 1:
                    agregarMaestro();
                    break;
                case 2:
                    actualizarMaestro();
                    break;
                case 3:
                    mostrarMaestros();
                    break;
                case 4:
                    eliminarEmpleado();
                    break;
                case 5:
                    buscarEmpleado();
                    break;
                case 6:
                    System.out.println("Saliendo.................");
                    break;
                default:
                    System.out.println("Obcion incorrecta");
                    break;
            }
        }

    }
}
