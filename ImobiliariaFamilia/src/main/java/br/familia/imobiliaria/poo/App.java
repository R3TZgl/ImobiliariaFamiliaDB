package br.familia.imobiliaria.poo;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class App
{
    public static void main( String[] args )
    {
        ClienteDAO pessoaDAO = new ClienteDAO();
        pessoaDAO.deletarPeloId(1);
        Cliente p1 = new Cliente();
        p1.setNome("João");
        p1.setCpf("1234");
        p1.setTelefone("1234");
        p1.setEmail("1234");

        pessoaDAO.inserir(p1);
    }
}
