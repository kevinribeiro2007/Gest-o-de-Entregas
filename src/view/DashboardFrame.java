package view;

import dao.DashboardDAO;
import dao.RelatorioDAO;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("Gestão de Entregas");
        setSize(1050, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(13, 17, 23));

        DashboardDAO dao = new DashboardDAO();

        int totalClientes = dao.contarClientes();
        int totalMotoristas = dao.contarMotoristas();
        int totalEntregas = dao.contarEntregas();
        int totalPendentes = dao.contarPendentes();

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 250, 680);
        sidebar.setBackground(new Color(7, 14, 24));
        sidebar.setLayout(null);
        add(sidebar);

        JLabel logo = new JLabel("LOGÍSTICA PRO");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logo.setBounds(25, 50, 220, 40);
        sidebar.add(logo);

        JButton btnNovaEntrega = criarBotao("Nova Entrega", 150);
        JButton btnLista = criarBotao("Ver Entregas", 220);
        JButton btnClientes = criarBotao("Clientes", 290);
        JButton btnMotoristas = criarBotao("Motoristas", 360);
        JButton btnRelatorio = criarBotao("Relatório PDF", 430);
        JButton btnSair = criarBotao("Sair", 540);

        sidebar.add(btnNovaEntrega);
        sidebar.add(btnLista);
        sidebar.add(btnClientes);
        sidebar.add(btnMotoristas);
        sidebar.add(btnRelatorio);
        sidebar.add(btnSair);

        // Área principal
        JLabel titulo = new JLabel("Dashboard");
        titulo.setBounds(330, 50, 300, 40);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 34));
        add(titulo);

        JLabel subtitulo = new JLabel("Sistema de Gestão de Entregas");
        subtitulo.setBounds(330, 95, 350, 30);
        subtitulo.setForeground(Color.LIGHT_GRAY);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        add(subtitulo);

        add(criarCard("Clientes", String.valueOf(totalClientes), 330, 180));
        add(criarCard("Motoristas", String.valueOf(totalMotoristas), 580, 180));
        add(criarCard("Entregas", String.valueOf(totalEntregas), 330, 380));
        add(criarCard("Pendentes", String.valueOf(totalPendentes), 580, 380));

        // Eventos
        btnNovaEntrega.addActionListener(e ->
                new EntregaFrame().setVisible(true));

        btnLista.addActionListener(e ->
                new ListaEntregasFrame().setVisible(true));

        btnClientes.addActionListener(e ->
                new ClienteFrame().setVisible(true));

        btnMotoristas.addActionListener(e ->
                new MotoristaFrame().setVisible(true));

        btnRelatorio.addActionListener(e -> {
            RelatorioDAO relatorio = new RelatorioDAO();
            relatorio.gerarPDF();

            JOptionPane.showMessageDialog(
                    this,
                    "Relatório PDF gerado com sucesso!"
            );
        });

        btnSair.addActionListener(e -> System.exit(0));
    }

    private JButton criarBotao(String texto, int y) {
        JButton btn = new JButton(texto);
        btn.setBounds(25, y, 190, 50);
        btn.setBackground(new Color(28, 37, 52));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        return btn;
    }

    private JPanel criarCard(String titulo, String valor, int x, int y) {
        JPanel card = new JPanel();
        card.setBounds(x, y, 200, 140);
        card.setLayout(null);
        card.setBackground(new Color(28, 37, 52));
        card.setBorder(BorderFactory.createLineBorder(
                new Color(52, 152, 219), 2));

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setBounds(20, 20, 160, 30);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        card.add(lblTitulo);

        JLabel lblValor = new JLabel(valor, SwingConstants.CENTER);
        lblValor.setBounds(20, 65, 160, 40);
        lblValor.setForeground(new Color(52, 152, 219));
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 34));
        card.add(lblValor);

        return card;
    }
}