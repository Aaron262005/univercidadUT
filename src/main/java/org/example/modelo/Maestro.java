package org.example.modelo;

import org.example.interfaces.Ensenador;
import org.example.interfaces.Evaluador;

public class Maestro extends PersonaUT implements Ensenador, Evaluador {
    private int numEmpleado;
    private String puesto;
    private double sueldo;

    public Maestro(){}

    public Maestro(String nombre, String curp, int numEmpleado, String puesto, double sueldo) {
        super(nombre, curp);
        setNumEmpleado(numEmpleado);
        setPuesto(puesto);
        setSueldo(sueldo);
    }

    public int getNumEmpleado() {
        return numEmpleado;
    }

    public void setNumEmpleado(int numEmpleado) {
        if(numEmpleado > 2000000000 && numEmpleado < 2140000000){
            this.numEmpleado = numEmpleado;
        }else{
            System.out.println("Numero de Empleado no valido");
        }
}

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        if (puesto.isEmpty() || puesto .isBlank()){
            System.out.println("El puesto es requerido");
        }else{
            this.puesto = puesto;
        }

    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        if(sueldo < 0 ){
            System.out.println("Sueldo no valido");
        }else{
            this.sueldo = sueldo;
        }
    }
    @Override
    public String mostrarTipoPersona(){
        return "----------EMPLEADO----------";
    }
    @Override
    public void ensenar(){
        System.out.println("El empleado "+getNombre()+" esta enseñando");
    }
    @Override
    public void evaluar(){
        System.out.println("El empleado "+getNombre()+ " esta evaluando a un alumno");
    }
    @Override
    public String toString(){
        return mostrarTipoPersona() +"\n"+
                "Numero de Empleado: " + getNumEmpleado() +"\n"+
               "Nombre del Empleado: "+getNombre() + "\n"+
               "Puesto del Empleado: " + getPuesto()+ "\n"+
               "Sueldo del Empleado: " + getSueldo();

    }
}
