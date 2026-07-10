package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // Garbage Collector == cuando ya no tienes espacio en la ram
    // para almacenar mas objeptos
    // revisa variables y objeptos que no estes utilizando y las elimina
    // static = para que no cambien o crean una copia nueva
    // final= no  cambia valor
    static private  final String url = "jdbc:mysql://localhost:3306/univercidadut";
    static private final String user = "root";
    static private final String password = "aaron2005";

    // crear una variable de tipo conetion
    public static Connection conectar(){
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(url,user,password);
            System.out.println("Conexion realizada corectamente");


        }
        catch (SQLException err){
            System.out.println("Error al conectar con el SQL  "+err.getMessage()
            );
        }
        return  conexion;
    }

}
