package com.almacenfinal;

import com.almacenfinal.conexion.Conexion;
import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = Conexion.conectar()) {

            System.out.println("================================");
            System.out.println("CONEXION EXITOSA");
            System.out.println("================================");
            System.out.println("Base de datos: " + conexion.getCatalog());
            System.out.println("Servidor conectado correctamente.");

        } catch (SQLException e) {

            System.out.println("ERROR AL CONECTAR CON SQL SERVER");
            e.printStackTrace();

        }
    }
}

