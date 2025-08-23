package br.familia.imobiliaria.poo;

import java.sql.*;

public class ConsultaImovel {
    public static void main(String[] args) {
        String password = "univille";
        String url = "jdbc:mysql://localhost:3306/poo_2";
        String user = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            String select = "SELECT id, tipo, endereco, cidade, uf, cep, quartos, banheiros, mobiliado, valor_aluguel_sugerido, status FROM imoveis;";
            PreparedStatement pre = con.prepareStatement(select);
            ResultSet rs = pre.executeQuery();

            while (rs.next()) {
                long id = rs.getLong("id");
                String tipo = rs.getString("tipo");
                String endereco = rs.getString("endereco");
                String cidade = rs.getString("cidade");
                String uf = rs.getString("uf");
                String cep = rs.getString("cep");
                byte quartos = rs.getByte("quartos");
                byte banheiros = rs.getByte("banheiros");
                boolean mobiliado = rs.getBoolean("mobiliado");
                double valorAluguel = rs.getDouble("valor_aluguel_sugerido");
                String status = rs.getString("status");

                System.out.println("Imóvel ID: " + id +
                        " | Tipo: " + tipo +
                        " | Endereço: " + endereco +
                        " | Cidade: " + cidade + "/" + uf +
                        " | CEP: " + cep +
                        " | Quartos: " + quartos +
                        " | Banheiros: " + banheiros +
                        " | Mobiliado: " + (mobiliado ? "Sim" : "Não") +
                        " | Valor sugerido: R$" + valorAluguel +
                        " | Status: " + status);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
