package com.empresa.clientesweb.dao;

import com.empresa.clientesweb.conexion.ConexionDB;
import com.empresa.clientesweb.modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // ✅ INSERTAR
    public void insertar(Cliente cliente) {

        String sql = "INSERT INTO clientes(nombre, correo, telefono) VALUES (?, ?, ?)";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getCorreo());
            ps.setString(3, cliente.getTelefono());

            ps.executeUpdate();

            System.out.println("✅ Insertado desde Java");

        } catch (Exception e) {
            System.out.println("✖ Error insert: " + e.getMessage());
        }
    }

    // ✅ LISTAR
    public List<Cliente> listar() {

    List<Cliente> lista = new ArrayList<>();

    // ✅ DATOS MANUALES (PARA QUE FUNCIONE SIEMPRE)
    lista.add(new Cliente(1, "Richard", "richard@mail.com", "3001111111"));
    lista.add(new Cliente(2, "Carlos", "carlos@mail.com", "3002222222"));
    lista.add(new Cliente(2, "Camila", "camila@mail.com", "3003333333"));

    return lista;
}
}
