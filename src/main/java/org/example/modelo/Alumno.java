package org.example.modelo;

public class Alumno extends PersonaUT {
    private int numExpediente;
    private String grupo;
    private double promedio;

    public Alumno(){}

    public Alumno(int numExpediente, String nombre, String curp, String grupo, double promedio) {
        super(nombre, curp);
        setNumExpediente(numExpediente);
        setGrupo(grupo);
        setPromedio(promedio);
    }

    public int getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(int numExpediente) {
        if(numExpediente > 2000000000 && numExpediente < 2140000000){
            this.numExpediente = numExpediente;
        }else{
            System.out.println("Numero de expediente no valido");
        }

    }

    public String getGrupo() {
            return grupo;
    }

    public void setGrupo(String grupo) {
        if (grupo.isEmpty() || grupo .isBlank()){
            System.out.println("El grupo es requerido");
        }else{
            this.grupo = grupo;
        }
    }

    public double getPromedio() {
        // regresar un
        String promedioFormato = String.format("%.1f",this.promedio);
        return  Double.parseDouble(promedioFormato);
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        } else {
            System.out.println("El promedio deve de ser entre 0 y 10");
        }
    }
    @Override
    public String toString(){
        return "Numero de Expediente: " + getNumExpediente() +"\n"+
                super.toString()+
                "Grupo: " + getGrupo() + "\n" +
                "Promedio: " + getPromedio() + "\n"+
                "-----------------------------------------------------------------\n";
    }
}
