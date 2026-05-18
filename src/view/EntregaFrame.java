package view;

import dao.ClienteDAO;
import dao.EntregaDAO;
import dao.MotoristaDAO;
import modelo.Cliente;
import modelo.Entrega;
import modelo.Motorista;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EntregaFrame extends JFrame {

    private JComboBox<String> comboClientes;
    private JComboBox<String> comboMotoristas;

    private JTextField txtOrigem;
    private JTextField txtDestino;
    private JTextField txtDescricao;
    private JTextField txtValorFrete;
    private JTextField txtStatus;
    private JTextField txtDataSaida;
    private JTextField txtDataEntrega;

    private List<Cliente> clientes;
    private List<Motorista> motoristas;

    public EntregaFrame() {

        setTitle("Nova Entrega");
        setSize(600, 750);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(24, 28, 33));

        JLabel titulo = new JLabel("Cadastrar Nova Entrega");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setBounds(140, 20, 350, 35);
        add(titulo);

        criarCombos();

        txtOrigem = criarCampo("Origem", 190);
        txtDestino = criarCampo("Destino", 250);
        txtDescricao = criarCampo("Descrição da Carga", 310);
        txtValorFrete = criarCampo("Valor do Frete", 370);
        txtStatus = criarCampo("Status", 430);
        txtDataSaida = criarCampo("Data Saída", 490);
        txtDataEntrega = criarCampo("Data Entrega", 550);

        JButton btnSalvar = new JButton("Salvar Entrega");
        btnSalvar.setBounds(200, 630, 180, 40);
        estilizarBotao(btnSalvar);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> salvarEntrega());
    }

    private void criarCombos() {

        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setForeground(Color.WHITE);
        lblCliente.setBounds(80, 80, 200, 20);
        add(lblCliente);

        comboClientes = new JComboBox<>();
        comboClientes.setBounds(80, 105, 420, 35);
        add(comboClientes);

        JLabel lblMotorista = new JLabel("Motorista");
        lblMotorista.setForeground(Color.WHITE);
        lblMotorista.setBounds(80, 140, 200, 20);
        add(lblMotorista);

        comboMotoristas = new JComboBox<>();
        comboMotoristas.setBounds(80, 165, 420, 35);
        add(comboMotoristas);

        ClienteDAO clienteDAO = new ClienteDAO();
        clientes = clienteDAO.listar();

        for (Cliente c : clientes) {
            comboClientes.addItem(c.getNome());
        }

        MotoristaDAO motoristaDAO = new MotoristaDAO();
        motoristas = motoristaDAO.listar();

        for (Motorista m : motoristas) {
            comboMotoristas.addItem(m.getNome());
        }
    }

    private JTextField criarCampo(String label, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(80, y, 200, 20);
        add(lbl);

        JTextField txt = new JTextField();
        txt.setBounds(80, y + 25, 420, 35);
        add(txt);

        return txt;
    }

    private void estilizarBotao(JButton botao) {
        botao.setBackground(new Color(52, 152, 219));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder());
        botao.setFont(new Font("Segoe UI", Font.BOLD, 15));
    }

    private void salvarEntrega() {

        try {
            Cliente clienteSelecionado =
                    clientes.get(comboClientes.getSelectedIndex());

            Motorista motoristaSelecionado =
                    motoristas.get(comboMotoristas.getSelectedIndex());

            Entrega entrega = new Entrega(
                    0,
                    clienteSelecionado.getId(),
                    motoristaSelecionado.getId(),
                    txtOrigem.getText(),
                    txtDestino.getText(),
                    txtDescricao.getText(),
                    Double.parseDouble(txtValorFrete.getText()),
                    txtStatus.getText(),
                    txtDataSaida.getText(),
                    txtDataEntrega.getText()
            );

            EntregaDAO dao = new EntregaDAO();

            if (dao.salvar(entrega)) {
                JOptionPane.showMessageDialog(this, "Entrega salva!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}