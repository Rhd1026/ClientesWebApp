package com.empresa.clientesweb.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL =
"jdbc:sqlserver://PC-RICHARD\\SQLEXPRESS:1433;databaseName=clientes_db;encrypt=false";

    private static final String USER = "sa";
    private static final String PASSWORD = "Rhd25+.+";

    public static Connection conectar() {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conectado a SQL Server");
            return con;
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
            return null;
        }
    }
}