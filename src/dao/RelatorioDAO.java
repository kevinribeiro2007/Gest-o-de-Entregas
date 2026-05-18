package dao;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import conexao.Conexao;

import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RelatorioDAO {

    public void gerarPDF() {
        Document documento = new Document();

        try {
            PdfWriter.getInstance(documento,
                    new FileOutputStream("relatorio_entregas.pdf"));

            documento.open();

            documento.add(new Paragraph("RELATÓRIO DE ENTREGAS"));
            documento.add(new Paragraph(" "));

            PdfPTable tabela = new PdfPTable(5);

            tabela.addCell("ID");
            tabela.addCell("Origem");
            tabela.addCell("Destino");
            tabela.addCell("Frete");
            tabela.addCell("Status");

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM entregas";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                tabela.addCell(String.valueOf(rs.getInt("id")));
                tabela.addCell(rs.getString("origem"));
                tabela.addCell(rs.getString("destino"));
                tabela.addCell(String.valueOf(rs.getDouble("valor_frete")));
                tabela.addCell(rs.getString("status"));
            }

            documento.add(tabela);
            documento.close();

            System.out.println("PDF gerado com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro PDF: " + e.getMessage());
        }
    }
}