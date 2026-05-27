package com.empresa.clientesweb.servlet;

import com.empresa.clientesweb.dao.ClienteDAO;
import com.empresa.clientesweb.modelo.Cliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/cliente")
public class ClienteServlet extends HttpServlet {

    ClienteDAO dao = new ClienteDAO();

    // ✅ GET
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Cliente> lista = dao.listar();
        request.setAttribute("clientes", lista);
        request.getRequestDispatcher("listar.jsp").forward(request, response);
    }

    // ✅ POST
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String telefono = request.getParameter("telefono");

        Cliente c = new Cliente(nombre, correo, telefono);
        dao.insertar(c);

        response.sendRedirect("cliente");
    }
}