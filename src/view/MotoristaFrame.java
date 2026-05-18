package view;

import javax.swing.*;
import java.awt.*;

public class MotoristaFrame extends JFrame {

    public MotoristaFrame() {
        setTitle("Cadastro de Motoristas");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(13, 17, 23));

        JLabel titulo = new JLabel("Cadastro de Motoristas");
        titulo.setBounds(180, 30, 350, 40);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(titulo);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(80, 120, 100, 25);
        lblNome.setForeground(Color.WHITE);
        add(lblNome);

        JTextField txtNome = new JTextField();
        txtNome.setBounds(200, 120, 300, 30);
        add(txtNome);

        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(80, 180, 100, 25);
        lblTelefone.setForeground(Color.WHITE);
        add(lblTelefone);

        JTextField txtTelefone = new JTextField();
        txtTelefone.setBounds(200, 180, 300, 30);
        add(txtTelefone);

        JLabel lblVeiculo = new JLabel("Veículo:");
        lblVeiculo.setBounds(80, 240, 100, 25);
        lblVeiculo.setForeground(Color.WHITE);
        add(lblVeiculo);

        JTextField txtVeiculo = new JTextField();
        txtVeiculo.setBounds(200, 240, 300, 30);
        add(txtVeiculo);

        JLabel lblPlaca = new JLabel("Placa:");
        lblPlaca.setBounds(80, 300, 100, 25);
        lblPlaca.setForeground(Color.WHITE);
        add(lblPlaca);

        JTextField txtPlaca = new JTextField();
        txtPlaca.setBounds(200, 300, 300, 30);
        add(txtPlaca);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(250, 380, 180, 40);
        btnSalvar.setBackground(new Color(52, 152, 219));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFocusPainted(false);
        add(btnSalvar);

        btnSalvar.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Motorista salvo com sucesso!"));
    }
}