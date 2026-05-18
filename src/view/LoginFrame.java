package view;

import dao.UsuarioDAO;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtSenha;

    public LoginFrame() {
        setTitle("Login - Gestão de Entregas");
        setSize(500, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(24, 28, 33));

        JLabel titulo = new JLabel("GESTÃO DE ENTREGAS");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setBounds(105, 40, 300, 35);
        add(titulo);

        JLabel subtitulo = new JLabel("Faça login para continuar");
        subtitulo.setForeground(Color.LIGHT_GRAY);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setBounds(155, 80, 200, 20);
        add(subtitulo);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(80, 140, 100, 20);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(80, 165, 320, 35);
        estilizarCampo(txtEmail);
        add(txtEmail);

        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setForeground(Color.WHITE);
        lblSenha.setBounds(80, 220, 100, 20);
        add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(80, 245, 320, 35);
        estilizarCampo(txtSenha);
        add(txtSenha);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(170, 315, 140, 40);
        estilizarBotao(btnEntrar);
        add(btnEntrar);

        btnEntrar.addActionListener(e -> fazerLogin());
    }

    private void fazerLogin() {
        String email = txtEmail.getText();
        String senha = new String(txtSenha.getPassword());

        Usuario usuario = new Usuario(email, senha);
        UsuarioDAO dao = new UsuarioDAO();

        if (dao.autenticar(usuario)) {
            new DashboardFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Email ou senha inválidos.");
        }
    }

    private void estilizarCampo(JTextField campo) {
        campo.setBackground(new Color(35, 41, 48));
        campo.setForeground(Color.WHITE);
        campo.setCaretColor(Color.WHITE);
        campo.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    private void estilizarBotao(JButton botao) {
        botao.setBackground(new Color(52, 152, 219));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder());
        botao.setFont(new Font("Segoe UI", Font.BOLD, 15));
    }

    public static void main(String[] args) {
        new LoginFrame().setVisible(true);
    }   
}