package view;

import conexao.Conexao;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ClienteFrame extends JFrame {

    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTextField txtEndereco;
    private JTextField txtCidade;
    private JTextField txtEstado;

    public ClienteFrame() {
        setTitle("Cadastro de Clientes");
        setSize(550, 550);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(24, 28, 33));

        JLabel titulo = new JLabel("Cadastrar Cliente");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setBounds(150, 20, 250, 35);
        add(titulo);

        txtNome = criarCampo("Nome", 90);
        txtTelefone = criarCampo("Telefone", 160);
        txtEndereco = criarCampo("Endereço", 230);
        txtCidade = criarCampo("Cidade", 300);
        txtEstado = criarCampo("Estado", 370);

        JButton btnSalvar = new JButton("Salvar Cliente");
        btnSalvar.setBounds(170, 450, 180, 40);
        estilizarBotao(btnSalvar);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> salvarCliente());
    }

    private JTextField criarCampo(String label, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(70, y, 200, 20);
        add(lbl);

        JTextField txt = new JTextField();
        txt.setBounds(70, y + 25, 380, 35);
        add(txt);

        return txt;
    }

    private void estilizarBotao(JButton botao) {
        botao.setBackground(new Color(52, 152, 219));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder());
        botao.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    private void salvarCliente() {

        String sql = "INSERT INTO clientes(nome, telefone, endereco, cidade, estado) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, txtNome.getText());
            stmt.setString(2, txtTelefone.getText());
            stmt.setString(3, txtEndereco.getText());
            stmt.setString(4, txtCidade.getText());
            stmt.setString(5, txtEstado.getText());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Cliente salvo com sucesso!");

            limparCampos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtTelefone.setText("");
        txtEndereco.setText("");
        txtCidade.setText("");
        txtEstado.setText("");
    }
}