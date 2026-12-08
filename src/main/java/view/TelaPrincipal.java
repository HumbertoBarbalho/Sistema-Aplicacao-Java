package view;

import connection.ConnectionFactory;
import dao.ColmeiaDAO;
import dao.RegistroTemperaturaDAO;
import model.Colmeia;
import model.RegistroTemperatura;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TelaPrincipal extends JFrame
{

    private final Color VERDE_ESCURO = new Color(23, 75, 55);
    private final Color DOURADO = new Color(225, 185, 75);
    private final Color FUNDO = new Color(245, 245, 239);
    private final Color BRANCO = Color.WHITE;

    private JPanel painelConteudo;
    private CardLayout cardLayout;

    private final ColmeiaDAO colmeiaDAO = new ColmeiaDAO();
    private final RegistroTemperaturaDAO registroDAO = new RegistroTemperaturaDAO();

    // Componentes da aba Colmeias
    private JTextField txtIdentificacao;
    private JTextField txtEspecie;
    private JComboBox<String> cbStatusColmeia;
    private DefaultTableModel modeloTabelaColmeias;
    private JTable tabelaColmeias;

    // Componentes da aba Temperatura / Registros
    private JComboBox<Colmeia> cbColmeiaRegistro;
    private JTextField txtTemperatura;
    private JTextField txtUmidade;
    private JTextField txtResponsavel;
    private JTextField txtObservacao;
    private DefaultTableModel modeloTabelaRegistros;
    private JTable tabelaRegistros;

    // Resumo na tela inicial
    private JLabel lblResumoBanco;

    public TelaPrincipal() {
        setTitle("MonitoriaMELaço - ApiSense");
        setSize(1050, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(criarMenuLateral(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        painelConteudo = new JPanel(cardLayout);
        painelConteudo.setBackground(FUNDO);

        painelConteudo.add(criarTelaInicio(), "inicio");
        painelConteudo.add(criarTelaColmeias(), "colmeias");
        painelConteudo.add(criarTelaRegistros(), "registros");

        add(painelConteudo, BorderLayout.CENTER);

        ConnectionFactory.inicializarBanco();
        carregarDadosIniciais();
        cardLayout.show(painelConteudo, "inicio");
        setVisible(true);
    }

    private JPanel criarMenuLateral() {
        JPanel menu = new JPanel();
        menu.setBackground(VERDE_ESCURO);
        menu.setPreferredSize(new Dimension(260, 680));
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("MonitoriaMELaço");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(DOURADO);
        titulo.setBorder(BorderFactory.createEmptyBorder(35, 15, 40, 10));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        menu.add(titulo);

        menu.add(criarBotaoMenu("Início", "inicio"));
        menu.add(Box.createVerticalStrut(12));
        menu.add(criarBotaoMenu("Colmeias", "colmeias"));
        menu.add(Box.createVerticalStrut(12));
        menu.add(criarBotaoMenu("Temperatura & Registros", "registros"));

        return menu;
    }

    private JButton criarBotaoMenu(String texto, String tela) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 15));
        botao.setForeground(BRANCO);
        botao.setBackground(VERDE_ESCURO);
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(245, 45));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.addActionListener(e ->
        {
            carregarDadosIniciais();
            cardLayout.show(painelConteudo, tela);
        });

        return botao;
    }

    private JPanel criarTelaInicio()
    {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(FUNDO);

        JLabel titulo = new JLabel("Bem-vindo ao MonitoriaMELaço!");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(VERDE_ESCURO);
        titulo.setBorder(BorderFactory.createEmptyBorder(35, 35, 10, 10));
        painel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(2, 1, 15, 15));
        centro.setBackground(FUNDO);
        centro.setBorder(BorderFactory.createEmptyBorder(25, 35, 35, 35));

        JLabel descricao = new JLabel
                (
                "<html><div style='text-align:center;'>"
                        + "Sistema de monitoramento apícola integrado ao PostgreSQL.<br>"
                        + "Gerencie colmeias e acompanhe temperatura e umidade em tempo real."
                        + "</div></html>",
                        SwingConstants.CENTER
                );
        descricao.setFont(new Font("Arial", Font.PLAIN, 19));
        descricao.setForeground(VERDE_ESCURO);

        JPanel cartao = new JPanel(new BorderLayout());
        cartao.setBackground(BRANCO);
        cartao.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        cartao.add(descricao, BorderLayout.CENTER);
        centro.add(cartao);

        lblResumoBanco = new JLabel("Conectando ao banco de dados...", SwingConstants.CENTER);
        lblResumoBanco.setFont(new Font("Arial", Font.BOLD, 16));
        lblResumoBanco.setForeground(VERDE_ESCURO);
        centro.add(lblResumoBanco);

        painel.add(centro, BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarTelaColmeias() {
        JPanel painel = new JPanel(new BorderLayout(15, 15));
        painel.setBackground(FUNDO);
        painel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("Gerenciamento de Colmeias");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(VERDE_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        // Formulário
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BRANCO);
        form.setBorder(BorderFactory.createTitledBorder("Nova / Editar Colmeia"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtIdentificacao = new JTextField(15);
        txtEspecie = new JTextField(15);
        cbStatusColmeia = new JComboBox<>(new String[]{"ATIVA", "MANUTENCAO", "INATIVA"});

        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("Identificação:"), gbc);
        gbc.gridx = 1; form.add(txtIdentificacao, gbc);

        gbc.gridx = 2; form.add(new JLabel("Espécie da Abelha:"), gbc);
        gbc.gridx = 3; form.add(txtEspecie, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1; form.add(cbStatusColmeia, gbc);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        botoes.setBackground(BRANCO);

        JButton btnCadastrar = estilizarBotao("Cadastrar", VERDE_ESCURO, BRANCO);
        JButton btnAtualizar = estilizarBotao("Atualizar Selecionada", DOURADO, Color.BLACK);
        JButton btnExcluir = estilizarBotao("Excluir Selecionada", new Color(175, 50, 50), BRANCO);

        botoes.add(btnCadastrar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);

        gbc.gridx = 2; gbc.gridy = 1; gbc.gridwidth = 2;
        form.add(botoes, gbc);

        // Tabela
        modeloTabelaColmeias = new DefaultTableModel(new String[]{"ID", "Identificação", "Espécie", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaColmeias = new JTable(modeloTabelaColmeias);
        tabelaColmeias.setRowHeight(26);

        tabelaColmeias.getSelectionModel().addListSelectionListener(e -> {
            int row = tabelaColmeias.getSelectedRow();
            if (row >= 0) {
                txtIdentificacao.setText(modeloTabelaColmeias.getValueAt(row, 1).toString());
                Object esp = modeloTabelaColmeias.getValueAt(row, 2);
                txtEspecie.setText(esp != null ? esp.toString() : "");
                Object st = modeloTabelaColmeias.getValueAt(row, 3);
                if (st != null) {
                    cbStatusColmeia.setSelectedItem(st.toString());
                }
            }
        });

        btnCadastrar.addActionListener(e -> {
            try {
                Colmeia c = new Colmeia(
                        txtIdentificacao.getText().trim(),
                        txtEspecie.getText().trim(),
                        cbStatusColmeia.getSelectedItem().toString()
                );
                colmeiaDAO.cadastrar(c);
                limparFormColmeia();
                carregarDadosIniciais();
                JOptionPane.showMessageDialog(this, "Colmeia cadastrada com sucesso!");
            } catch (Exception ex) {
                mostrarErro(ex);
            }
        });

        btnAtualizar.addActionListener(e ->
        {
            int row = tabelaColmeias.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Selecione uma colmeia na tabela para atualizar.");
                return;
            }
            try {
                Colmeia c = new Colmeia();
                c.setId((int) modeloTabelaColmeias.getValueAt(row, 0));
                c.setIdentificacao(txtIdentificacao.getText().trim());
                c.setEspecieAbelha(txtEspecie.getText().trim());
                c.setStatus(cbStatusColmeia.getSelectedItem().toString());
                colmeiaDAO.atualizar(c);
                limparFormColmeia();
                carregarDadosIniciais();
                JOptionPane.showMessageDialog(this, "Colmeia atualizada!");
            }
            catch (Exception ex)
            {
                mostrarErro(ex);
            }
        });

        btnExcluir.addActionListener(e ->
        {
            int row = tabelaColmeias.getSelectedRow();
            if (row < 0)
            {
                JOptionPane.showMessageDialog(this, "Selecione uma colmeia na tabela para excluir.");
                return;
            }
            int id = (int) modeloTabelaColmeias.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Excluir a colmeia ID " + id + " e todos os seus registros?",
                    "Confirmar exclusão", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    colmeiaDAO.excluir(id);
                    limparFormColmeia();
                    carregarDadosIniciais();
                }
                catch (Exception ex)
                {
                    mostrarErro(ex);
                }
            }
        });

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(FUNDO);
        centro.add(form, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabelaColmeias), BorderLayout.CENTER);

        painel.add(centro, BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarTelaRegistros()
    {
        JPanel painel = new JPanel(new BorderLayout(15, 15));
        painel.setBackground(FUNDO);
        painel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("Registros de Temperatura e Umidade");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(VERDE_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BRANCO);
        form.setBorder(BorderFactory.createTitledBorder("Nova Medição / Filtro por Colmeia"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cbColmeiaRegistro = new JComboBox<>();
        txtTemperatura = new JTextField(8);
        txtUmidade = new JTextField(8);
        txtResponsavel = new JTextField(12);
        txtObservacao = new JTextField(20);

        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("Colmeia:"), gbc);
        gbc.gridx = 1; form.add(cbColmeiaRegistro, gbc);

        gbc.gridx = 2; form.add(new JLabel("Temperatura (°C):"), gbc);
        gbc.gridx = 3; form.add(txtTemperatura, gbc);

        gbc.gridx = 4; form.add(new JLabel("Umidade (%):"), gbc);
        gbc.gridx = 5; form.add(txtUmidade, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(new JLabel("Responsável:"), gbc);
        gbc.gridx = 1; form.add(txtResponsavel, gbc);

        gbc.gridx = 2; form.add(new JLabel("Observação:"), gbc);
        gbc.gridx = 3; gbc.gridwidth = 3; form.add(txtObservacao, gbc);
        gbc.gridwidth = 1;

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        botoes.setBackground(BRANCO);

        JButton btnRegistrar = estilizarBotao("Salvar Medição", VERDE_ESCURO, BRANCO);
        JButton btnExcluirReg = estilizarBotao("Excluir Medição Selecionada", new Color(175, 50, 50), BRANCO);
        botoes.add(btnRegistrar);
        botoes.add(btnExcluirReg);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 6;
        form.add(botoes, gbc);

        modeloTabelaRegistros = new DefaultTableModel(
                new String[]{"ID", "Temp (°C)", "Umidade (%)", "Classificação", "Responsável", "Data/Hora", "Observação"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaRegistros = new JTable(modeloTabelaRegistros);
        tabelaRegistros.setRowHeight(26);

        cbColmeiaRegistro.addActionListener(e -> atualizarTabelaRegistros());

        btnRegistrar.addActionListener(e -> {
            Colmeia selecionada = (Colmeia) cbColmeiaRegistro.getSelectedItem();
            if (selecionada == null) {
                JOptionPane.showMessageDialog(this, "Cadastre ou selecione uma colmeia primeiro.");
                return;
            }
            try {
                RegistroTemperatura reg = new RegistroTemperatura();
                reg.setColmeiaId(selecionada.getId());
                reg.setTemperatura(Double.parseDouble(txtTemperatura.getText().trim().replace(",", ".")));
                reg.setUmidade(Double.parseDouble(txtUmidade.getText().trim().replace(",", ".")));
                reg.setResponsavel(txtResponsavel.getText().trim());
                reg.setObservacao(txtObservacao.getText().trim());

                registroDAO.cadastrar(reg);
                txtTemperatura.setText("");
                txtUmidade.setText("");
                txtObservacao.setText("");
                atualizarTabelaRegistros();
                JOptionPane.showMessageDialog(this, "Medição registrada no banco!");
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Informe números válidos para temperatura e umidade.");
            } catch (Exception ex) {
                mostrarErro(ex);
            }
        });

        btnExcluirReg.addActionListener(e -> {
            int row = tabelaRegistros.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Selecione uma medição na tabela para excluir.");
                return;
            }
            int id = (int) modeloTabelaRegistros.getValueAt(row, 0);
            try {
                registroDAO.excluir(id);
                atualizarTabelaRegistros();
            } catch (Exception ex) {
                mostrarErro(ex);
            }
        });

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(FUNDO);
        centro.add(form, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabelaRegistros), BorderLayout.CENTER);

        painel.add(centro, BorderLayout.CENTER);
        return painel;
    }

    private void carregarDadosIniciais() {
        try {
            List<Colmeia> colmeias = colmeiaDAO.listarTodas();

            modeloTabelaColmeias.setRowCount(0);
            cbColmeiaRegistro.removeAllItems();

            for (Colmeia c : colmeias) {
                modeloTabelaColmeias.addRow(new Object[]{
                        c.getId(), c.getIdentificacao(), c.getEspecieAbelha(), c.getStatus()
                });
                cbColmeiaRegistro.addItem(c);
            }

            lblResumoBanco.setText("Conectado ao PostgreSQL (apisens) — " + colmeias.size() + " colmeia(s) cadastrada(s).");
            atualizarTabelaRegistros();
        } catch (Exception ex) {
            lblResumoBanco.setText("Falha na conexão com o banco: " + ex.getMessage());
        }
    }

    private void atualizarTabelaRegistros() {
        modeloTabelaRegistros.setRowCount(0);
        Colmeia selecionada = (Colmeia) cbColmeiaRegistro.getSelectedItem();
        if (selecionada == null) {
            return;
        }
        try {
            List<RegistroTemperatura> registros = registroDAO.listarPorColmeia(selecionada.getId());
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            for (RegistroTemperatura r : registros) {
                String statusTermico = classificarTemperatura(r.getTemperatura());
                String dataFormatada = r.getDataHora() != null ? r.getDataHora().format(fmt) : "-";
                modeloTabelaRegistros.addRow(new Object[]{
                        r.getId(),
                        r.getTemperatura(),
                        r.getUmidade(),
                        statusTermico,
                        r.getResponsavel(),
                        dataFormatada,
                        r.getObservacao()
                });
            }
        } catch (Exception ex) {
            mostrarErro(ex);
        }
    }

    private String classificarTemperatura(double temp) {
        if (temp >= 33.0 && temp <= 36.0) {
            return "IDEAL";
        } else if ((temp >= 31.0 && temp < 33.0) || (temp > 36.0 && temp <= 37.5)) {
            return "ATENÇÃO";
        } else {
            return "CRÍTICO";
        }
    }

    private void limparFormColmeia() {
        txtIdentificacao.setText("");
        txtEspecie.setText("");
        cbStatusColmeia.setSelectedIndex(0);
        tabelaColmeias.clearSelection();
    }

    private JButton estilizarBotao(String texto, Color fundo, Color textoCor) {
        JButton btn = new JButton(texto);
        btn.setBackground(fundo);
        btn.setForeground(textoCor);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        return btn;
    }

    private void mostrarErro(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaPrincipal::new);
    }
}