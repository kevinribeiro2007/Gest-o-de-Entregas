package dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDAO {

    public int contarClientes() {
        return executarCount("SELECT COUNT(*) FROM clientes");
    }

    public int contarMotoristas() {
        return executarCount("SELECT COUNT(*) FROM motoristas");
    }

    public int contarEntregas() {
        return executarCount("SELECT COUNT(*) FROM entregas");
    }

    public int contarPendentes() {
        return executarCount(
                "SELECT COUNT(*) FROM entregas WHERE status = 'PENDENTE'"
        );
    }

    private int executarCount(String sql) {
        int total = 0;

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                total = rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println("Erro dashboard: " + e.getMessage());
        }

        return total;
    }
}