package org.example.modelo;

import java.util.Locale;

public abstract class PersonaUT {
    private String nombre;
    private String curp;

    public PersonaUT(){
    }

    public PersonaUT(String nombre, String curp) {
        setNombre(nombre);
        setCurp(curp);
    }

    public String getNombre() {
        return nombre.toLowerCase();
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty() || nombre.isBlank()) {
            System.out.println("DATO INCORRECTO");
        } else {
            this.nombre = nombre;


        }
    }

    public String getCurp() {
        return curp.toLowerCase();
    }

    public void setCurp(String curp) {
        if(curp.isEmpty() || curp.isBlank()){
            System.out.println("DATO INCORRECTO");
        }else{
            this.curp = curp;
        }
    }
    public abstract String mostrarTipoPersona();

    @Override
    public String toString(){
        return "Nombre: " + getNombre() + "\n"+
                "CURP: " + getCurp()+ "\n";
    }
}
