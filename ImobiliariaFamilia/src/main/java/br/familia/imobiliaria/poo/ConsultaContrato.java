package br.familia.imobiliaria.poo;

import java.sql.*;

public class ConsultaContrato {
    public static void main(String[] args) {
        String password = "univille";
        String url = "jdbc:mysql://localhost:3306/poo_2";
        String user = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            String select = "SELECT id, imovel_id, cliente_id, valor_mensal, data_inicio, data_fim, dia_vencimento, status FROM contratos;";
            PreparedStatement pre = con.prepareStatement(select);
            ResultSet rs = pre.executeQuery();

            while (rs.next()) {
                long id = rs.getLong("id");
                long imovelId = rs.getLong("imovel_id");
                long clienteId = rs.getLong("cliente_id");
                double valorMensal = rs.getDouble("valor_mensal");
                Date dataInicio = rs.getDate("data_inicio");
                Date dataFim = rs.getDate("data_fim");
                byte diaVencimento = rs.getByte("dia_vencimento");
                String status = rs.getString("status");

                System.out.println("Contrato ID: " + id +
                        " | Imóvel: " + imovelId +
                        " | Cliente: " + clienteId +
                        " | Valor: R$" + valorMensal +
                        " | Início: " + dataInicio +
                        " | Fim: " + dataFim +
                        " | Vencimento: dia " + diaVencimento +
                        " | Status: " + status);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
