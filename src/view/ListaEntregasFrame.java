package view;

import dao.EntregaDAO;
import modelo.Entrega;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class ListaEntregasFrame extends JFrame {

    private JTable tabela;

    public ListaEntregasFrame() {
        setTitle("Lista de Entregas");
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(24, 28, 33));

        JLabel titulo = new JLabel("Gerenciamento de Entregas");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        add(titulo, BorderLayout.NORTH);

        tabela = new JTable();
        estilizarTabela();

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.getViewport().setBackground(new Color(35, 41, 48));
        scroll.setBorder(BorderFactory.createEmptyBorder());

        add(scroll, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setBackground(new Color(24, 28, 33));

        JButton btnEditar = criarBotao("Editar");
        JButton btnExcluir = criarBotao("Excluir");

        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        add(painelBotoes, BorderLayout.SOUTH);

        carregarTabela();

        btnEditar.addActionListener(e -> editarEntrega());
        btnExcluir.addActionListener(e -> excluirEntrega());
    }

    private void estilizarTabela() {
        tabela.setBackground(new Color(35, 41, 48));
        tabela.setForeground(Color.WHITE);
        tabela.setGridColor(new Color(60, 63, 65));
        tabela.setRowHeight(28);
        tabela.setSelectionBackground(new Color(52, 152, 219));
        tabela.setSelectionForeground(Color.WHITE);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JTableHeader header = tabela.getTableHeader();
        header.setBackground(new Color(18, 21, 26));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setPreferredSize(new Dimension(120, 40));
        botao.setBackground(new Color(52, 152, 219));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder());
        botao.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return botao;
    }

    private void carregarTabela() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Cliente");
        model.addColumn("Motorista");
        model.addColumn("Origem");
        model.addColumn("Destino");
        model.addColumn("Carga");
        model.addColumn("Frete");
        model.addColumn("Status");

        EntregaDAO dao = new EntregaDAO();
        List<Entrega> lista = dao.listar();

        for (Entrega e : lista) {
            model.addRow(new Object[]{
                    e.getId(),
                    e.getClienteId(),
                    e.getMotoristaId(),
                    e.getOrigem(),
                    e.getDestino(),
                    e.getDescricaoCarga(),
                    e.getValorFrete(),
                    e.getStatus()
            });
        }

        tabela.setModel(model);
    }

    private void excluirEntrega() {

        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma entrega.");
            return;
        }

        int id = Integer.parseInt(tabela.getValueAt(linha, 0).toString());

        EntregaDAO dao = new EntregaDAO();

        if (dao.excluir(id)) {
            JOptionPane.showMessageDialog(this, "Entrega excluída!");
            carregarTabela();
        }
    }

    private void editarEntrega() {

        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma entrega.");
            return;
        }

        Entrega entrega = new Entrega(
                Integer.parseInt(tabela.getValueAt(linha, 0).toString()),
                Integer.parseInt(tabela.getValueAt(linha, 1).toString()),
                Integer.parseInt(tabela.getValueAt(linha, 2).toString()),
                tabela.getValueAt(linha, 3).toString(),
                tabela.getValueAt(linha, 4).toString(),
                tabela.getValueAt(linha, 5).toString(),
                Double.parseDouble(tabela.getValueAt(linha, 6).toString()),
                tabela.getValueAt(linha, 7).toString(),
                "2026-04-29",
                "2026-04-30"
        );

        new EditarEntregaFrame(entrega).setVisible(true);
    }
}