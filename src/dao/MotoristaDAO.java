package dao;

import conexao.Conexao;
import modelo.Motorista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MotoristaDAO {

    public List<Motorista> listar() {
        List<Motorista> lista = new ArrayList<>();

        String sql = "SELECT * FROM motoristas";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Motorista m = new Motorista(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("veiculo"),
                        rs.getString("placa")
                );

                lista.add(m);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }
}