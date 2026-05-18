package dao;

import conexao.Conexao;
import modelo.Entrega;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EntregaDAO {

    public boolean salvar(Entrega entrega) {

        String sql = "INSERT INTO entregas "
                + "(cliente_id, motorista_id, origem, destino, descricao_carga, valor_frete, status, data_saida, data_entrega) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, entrega.getClienteId());
            stmt.setInt(2, entrega.getMotoristaId());
            stmt.setString(3, entrega.getOrigem());
            stmt.setString(4, entrega.getDestino());
            stmt.setString(5, entrega.getDescricaoCarga());
            stmt.setDouble(6, entrega.getValorFrete());
            stmt.setString(7, entrega.getStatus());
            stmt.setString(8, entrega.getDataSaida());
            stmt.setString(9, entrega.getDataEntrega());

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Erro salvar entrega: " + e.getMessage());
            return false;
        }
    }

    public List<Entrega> listar() {

        List<Entrega> lista = new ArrayList<>();

        String sql = "SELECT * FROM entregas";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Entrega entrega = new Entrega(
                        rs.getInt("id"),
                        rs.getInt("cliente_id"),
                        rs.getInt("motorista_id"),
                        rs.getString("origem"),
                        rs.getString("destino"),
                        rs.getString("descricao_carga"),
                        rs.getDouble("valor_frete"),
                        rs.getString("status"),
                        rs.getString("data_saida"),
                        rs.getString("data_entrega")
                );

                lista.add(entrega);
            }

        } catch (Exception e) {
            System.out.println("Erro listar: " + e.getMessage());
        }

        return lista;
    }

    public boolean excluir(int id) {

        String sql = "DELETE FROM entregas WHERE id = ?";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);
            stmt.executeUpdate();

            return true;

        } catch (Exception e) {
            System.out.println("Erro excluir: " + e.getMessage());
            return false;
        }
    }

    public boolean atualizar(Entrega entrega) {

        String sql = "UPDATE entregas SET "
                + "cliente_id=?, motorista_id=?, origem=?, destino=?, descricao_carga=?, "
                + "valor_frete=?, status=?, data_saida=?, data_entrega=? "
                + "WHERE id=?";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, entrega.getClienteId());
            stmt.setInt(2, entrega.getMotoristaId());
            stmt.setString(3, entrega.getOrigem());
            stmt.setString(4, entrega.getDestino());
            stmt.setString(5, entrega.getDescricaoCarga());
            stmt.setDouble(6, entrega.getValorFrete());
            stmt.setString(7, entrega.getStatus());
            stmt.setString(8, entrega.getDataSaida());
            stmt.setString(9, entrega.getDataEntrega());
            stmt.setInt(10, entrega.getId());

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Erro atualizar: " + e.getMessage());
            return false;
        }
    }
}