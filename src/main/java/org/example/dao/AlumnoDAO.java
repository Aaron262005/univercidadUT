package org.example.dao;

import com.mysql.cj.xdevapi.PreparableStatement;
import org.example.config.Conexion;
import org.example.modelo.Alumno;

import java.sql.*;
import java.util.ArrayList;
// ESTA LA LOGUICA DEL SQL "BASE DE DATOS" DONDE SE ALMACENA LA INFORMACION

//FORMA DE TRATAR DE AREGLAR EL ERROR DEL USUARIO " throws SQLException"
public class AlumnoDAO {
    public boolean incribirAlumno(Alumno alumno){
        boolean inscrito = false;
        String sql = "INSERT INTO alumnos VALUES (?,?,?,?,?)";
        // Conexion c = new Conexion();
        try(  Connection conexion = Conexion.conectar();
              PreparedStatement stm = conexion.prepareStatement(sql);){
            stm.setInt(1,alumno.getNumExpediente());
            stm.setString(2,alumno.getNombre());
            stm.setString(3,alumno.getCurp());
            stm.setString(4, alumno.getGrupo());
            stm.setDouble(5,alumno.getPromedio());
            stm.executeUpdate();

            System.out.println("Alumno inscrito correctamente");
        }catch (SQLException err){
            System.out.println("Error al inscribir el Alumno" + err.getMessage());
        }


        return inscrito;
    }
    // MOSTRAR REGISTROS
    // Clase publica
    // nos va a regresar un areglo
    public ArrayList<Alumno>cextraerAlumno(){
        ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
        String sql = "SELECT * FROM alumnos";
        // poner las dos lineas dentro de los parentesis del try
        // el tray se cierra terminando de usarlos
        try(Connection conexion = Conexion.conectar();
        PreparedStatement stm = conexion.prepareStatement(sql);) {
            // DECLARAR UNA VARIABLE PARA ALMACENAR LOS DATOS DE MySQL
            ResultSet rs = stm.executeQuery();
            while(rs.next()){
                Alumno alumno = new Alumno();
                alumno.setNumExpediente(rs.getInt("numExpediente"));
                alumno.setNombre(rs.getString("nombreAlum"));
                alumno.setCurp(rs.getString("curp"));
                alumno.setGrupo(rs.getString("grupo"));
                alumno.setPromedio(rs.getDouble("promedio"));

                alumnos.add(alumno);

            }
        }catch (SQLException err) {
            System.out.println("Error al extraer los datos de la tabla alumnos" + err.getMessage());
        }
        return alumnos;
    }
    // PARA ACTUALIZAR LA TABLA DE ALUMNOSÇ

    public  boolean actualizar(Alumno alumno){
        boolean actualizado = false;
        String sql = "UPDATE alumnos SET nombreAlum = ?, curp = ?, grupo = ?, promedio = ? WHERE numExpediente = ? ";
        try(Connection connection = Conexion.conectar();
        PreparedStatement stm = connection.prepareStatement(sql);){
            stm.setString(1,alumno.getNombre());
            stm.setString(2,alumno.getCurp());
            stm.setString(3,alumno.getGrupo());
            stm.setDouble(4,alumno.getPromedio());
            stm.setInt(5, alumno.getNumExpediente());
            //REGRESA CUANTOS ELEMENTOS fue afectados en la setencia sql
            int registrosAfectados = stm.executeUpdate()   ;
            if(registrosAfectados > 0){
                System.out.println("Tabla de aLumnos actualizado correctamente");
                actualizado = true;
            }else{
                System.out.println("Numero de expediente no se encontro");

            }

        }
        catch (SQLException err){
            System.out.println("Error al actualizar la tabla alumno"+err);
        }
        return actualizado;
    }
    // DAR DE VAJA ALUMNOS
    public boolean darBaja(int numExpediente){
        String sql = "DELETE FROM alumnos WHERE numExpediente = ?";
        try(Connection connection = Conexion.conectar();
        PreparedStatement stm = connection.prepareStatement(sql)){
            stm.setInt(1,numExpediente);
            if(stm.executeUpdate() > 0 ){
                System.out.println("Alumno se elimino Correctamente");
            }else {
                System.out.println("No se encontro  el expediente");
            }

        }catch (SQLException err){
            System.out.println("ERROR al eliminar alumno: "+ err.getMessage());
            return false;
        }
        return false;
    }
    // BUSCAR ALUMNO
    public Alumno buscarAlumno(int numeroExpediente){
        String sql = "SELECT * FROM alumnos WHERE numExpediente = ?";
        Alumno alumno = null;
        try(Connection conectar = Conexion.conectar();
            PreparedStatement stm = conectar.prepareStatement(sql)){

            stm.setInt(1,numeroExpediente);
            ResultSet rs = stm.executeQuery();

            if(rs.next()){
                System.out.println("\n----------DATOS DEL ALUMNO----------");
                System.out.println("Numero de Expediente: "+rs.getInt("numExpediente"));
                System.out.println("Nombre: "+rs.getString("nombreAlum"));
                System.out.println("CURP: "+rs.getString("curp"));
                System.out.println("Grupo: "+rs.getString("grupo"));
                System.out.println("Promedio: "+rs.getDouble("promedio"));

            }
        }catch (SQLException err){
            System.out.println("ERROR al buscar Alumno"+ err.getMessage());
        }
        return alumno;

    }
}
