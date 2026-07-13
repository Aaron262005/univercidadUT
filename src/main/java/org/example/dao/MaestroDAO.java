package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Alumno;
import org.example.modelo.Maestro;
import  java.sql.*;
import java.util.ArrayList;

public class MaestroDAO {
    public boolean agreagrMaestro (Maestro maestro){
        boolean agregar = false;
        String sql = "INSERT INTO maestros(numEmpleado, nombre, curp,puesto,sueldo) VALUES (?,?,?,?,?)";
        try( Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);){
            stm.setInt(1,maestro.getNumEmpleado());
            stm.setString(2,maestro.getNombre());
            stm.setString(3, maestro.getCurp());
            stm.setString(4,maestro.getPuesto());
            stm.setDouble(5,maestro.getSueldo());
            stm.executeUpdate();
            System.out.println("Maestro contratado correctamente ");
        }catch(SQLException err){
            System.out.println("Error al contratar maestro"+err.getMessage());
        }
        return agregar;
    }
    public ArrayList<Maestro>cextraerMaestro(){
        ArrayList<Maestro> maestros = new ArrayList<Maestro>();
        String sql = "SELECT * FROM maestros";

        try(Connection conexion = Conexion.conectar();
        PreparedStatement stm = conexion.prepareStatement(sql);){
            ResultSet rs = stm.executeQuery();
            while(rs.next()) {
                Maestro maestro = new Maestro();
                maestro.setNumEmpleado(rs.getInt("numEmpleado"));
                maestro.setNombre(rs.getString("nombre"));
                maestro.setCurp(rs.getString("curp"));
                maestro.setPuesto(rs.getString("puesto"));
                maestro.setSueldo(rs.getDouble("sueldo"));

                maestros.add(maestro);

            }

        }catch (SQLException err){
            System.out.println("Error al extraer los datos de la tabla de Maestros"+ err.getMessage());
        }
        return maestros;
    }
    public  boolean actualizarMaestro(Maestro maestro){
        boolean actualizado = false;
        String sql = "UPDATE maestros SET nombre = ?, curp = ?, puesto = ?, sueldo = ? WHERE numEmpleado = ? ";
        try(Connection connection = Conexion.conectar();
            PreparedStatement stm = connection.prepareStatement(sql);){
            stm.setString(1,maestro.getNombre());
            stm.setString(2,maestro.getCurp());
            stm.setString(3,maestro.getPuesto());
            stm.setDouble(4,maestro.getSueldo());
            stm.setInt(5,maestro.getNumEmpleado());
            //REGRESA CUANTOS ELEMENTOS fue afectados en la setencia sql
            int registrosAfectados = stm.executeUpdate()   ;
            if(registrosAfectados > 0){
                System.out.println("Tabla de maestros actualizado correctamente");
                actualizado = true;
            }else{
                System.out.println("Numero de empleado  no se encontro");

            }

        }
        catch (SQLException err){
            System.out.println("Error al actualizar la tabla empleado"+err);
        }
        return actualizado;
    }
    // DAR DE VALA A MAESTROS
    public boolean eliminarEmpleado(int numEmpleado){
        String sql = "DELETE FROM maestros WHERE numEmpleado = ?";
        try(Connection connection = Conexion.conectar();
        PreparedStatement stm = connection.prepareStatement(sql)){
            stm.setInt(1,numEmpleado);
            if(stm.executeUpdate() > 0){
                System.out.println("Maestro se elimino Correctamente");
            }else{
                System.out.println("No se encontro expediente");
            }
        }catch (SQLException err){
            System.out.println("ERROR al eliminar Empleado: "+ err.getMessage());
            return false;
        }
        return false;
    }
    // BUSCAR ELMPLEADO
    public Maestro buscarMaestro(int numEmpleado){
        String sql = "SELECT * FROM maestros WHERE numEmpleado = ?";
        Maestro maestro = null;
        try(Connection conectar = Conexion.conectar();
        PreparedStatement stm = conectar.prepareStatement(sql)){

            stm.setInt(1,numEmpleado);
            ResultSet rs = stm.executeQuery();

            if(rs.next()){
                System.out.println("\n----------DATOS DEL EMPLEADO----------");
                System.out.println("Numero de Empleado: "+rs.getInt("numEmpleado"));
                System.out.println("Nombre: "+rs.getString("nombre"));
                System.out.println("CURP: "+rs.getString("curp"));
                System.out.println("Puesto: "+rs.getString("puesto"));
                System.out.println("Sueldo: "+rs.getDouble("sueldo"));
            }
        }catch (SQLException err){
            System.out.println("ERROR al buscar Empleado"+err.getMessage());

        }
        return maestro;
    }
}
