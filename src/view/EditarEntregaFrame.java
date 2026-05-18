package view;

import dao.EntregaDAO;
import modelo.Entrega;

import javax.swing.*;
import java.awt.*;

public class EditarEntregaFrame extends JFrame {

    private JTextField txtStatus;
    private Entrega entrega;

    public EditarEntregaFrame(Entrega entrega) {
        this.entrega = entrega;

        setTitle("Editar Entrega");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(24, 28, 33));

        JLabel titulo = new JLabel("Editar Status da Entrega");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setBounds(85, 30, 300, 30);
        add(titulo);

        JLabel lblStatus = new JLabel("Novo Status");
        lblStatus.setForeground(Color.WHITE);
        lblStatus.setBounds(70, 100, 100, 20);
        add(lblStatus);

        txtStatus = new JTextField(entrega.getStatus());
        txtStatus.setBounds(70, 125, 300, 35);
        txtStatus.setBackground(new Color(35, 41, 48));
        txtStatus.setForeground(Color.WHITE);
        txtStatus.setCaretColor(Color.WHITE);
        txtStatus.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(txtStatus);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(150, 190, 140, 40);
        estilizarBotao(btnSalvar);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> salvarEdicao());
    }

    private void estilizarBotao(JButton botao) {
        botao.setBackground(new Color(52, 152, 219));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder());
        botao.setFont(new Font("Segoe UI", Font.BOLD, 15));
    }

    private void salvarEdicao() {

        Entrega novaEntrega = new Entrega(
                entrega.getId(),
                entrega.getClienteId(),
                entrega.getMotoristaId(),
                entrega.getOrigem(),
                entrega.getDestino(),
                entrega.getDescricaoCarga(),
                entrega.getValorFrete(),
                txtStatus.getText(),
                entrega.getDataSaida(),
                entrega.getDataEntrega()
        );

        EntregaDAO dao = new EntregaDAO();

        if (dao.atualizar(novaEntrega)) {
            JOptionPane.showMessageDialog(this, "Entrega atualizada!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar.");
        }
    }
}