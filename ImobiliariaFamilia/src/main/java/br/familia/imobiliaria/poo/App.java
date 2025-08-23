package br.familia.imobiliaria.poo;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class App
{
    public static void main( String[] args )
    {
        ClienteDAO clienteDAO = new ClienteDAO();
        Cliente p1 = new Cliente();
        p1.setNome("João");
        p1.setCpf("13081011981");
        p1.setTelefone("34268733");
        p1.setEmail("gretzlaff13@gmail.com");

        clienteDAO.inserir(p1);


        ContratoDAO contratoDAO = new ContratoDAO();
        Contrato c1 = new Contrato();
        c1.setNome("João");
        c1.setCpf("13081011981");
        c1.setTelefone("34268733");
        c1.setEmail("gretzlaff13@gmail.com");

        contratoDAO.inserir(c1);


        ImovelDAO imovelDAO = new ImovelDAO();
        Imovel i1 = new Imovel();
        i1.setNome("João");
        i1.setCpf("13081011981");
        i1.setTelefone("34268733");
        i1.setEmail("gretzlaff13@gmail.com");

        imovelDAO.inserir(i1);
    }
}
