package view;

import connection.ConnectionFactory;
import dao.ColmeiaDAO;
import dao.RegistroTemperaturaDAO;
import model.Colmeia;
import model.RegistroTemperatura;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TelaPrincipal extends JFrame
{

    // Definição das cores
    private final Color MARROM_ESCURO = new Color(133, 77, 13);
    private final Color MARROM_SELECIONADO = new Color(179, 117, 46);
    private final Color DOURADO = new Color(247, 226, 135);
    private final Color VERDE = new Color(142, 181, 118);
    private final Color FUNDO = new Color(248, 247, 222);
    private final Color BRANCO = Color.WHITE;
    private final Color CINZA_DESABILITADO = new Color(220, 220, 220);
    private final Color TEXTO_DESABILITADO = new Color(140, 140, 140);

    // Definição de dimensões
    private static final int LARGURA_MENU_EXPANDIDO = 260;
    private static final int LARGURA_MENU_RECOLHIDO = 80;
    private static final int ALTURA_BOTAO_MENU = 60;
    private static final int ESPACO_ENTRE_BOTOES = 0;
    private static final int RECUO_ESQUERDO_BOTAO = 24;
    private static final int ALTURA_TITULO_MENU = 104;

    // Foto do cartão da tela inicial: arquivo src/imagens/colmeia.jpg
    private static final String PASTA_IMAGENS = "imagens";
    private static final String IMAGEM_INICIO = "colmeia.jpg";

    private static final String DICA_SELECIONE_COLMEIA = "Selecione uma colmeia na tabela";
    private static final String DICA_SELECIONE_MEDICAO = "Selecione uma medição na tabela";

    private JPanel painelConteudo;
    private CardLayout cardLayout;

    // Menu lateral
    private JPanel menuLateral;
    private JLabel tituloMenu;
    private JButton botaoAlternarMenu;
    private boolean menuExpandido = false; // começa recolhido (seta para a direita)
    private final Map<String, JButton> botoesMenu = new LinkedHashMap<>();
    private final Map<String, String> textosMenu = new LinkedHashMap<>();
    private final Map<String, String> iconesMenu = new LinkedHashMap<>();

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
        menuLateral = new JPanel();
        menuLateral.setBackground(MARROM_ESCURO);
        menuLateral.setLayout(new BoxLayout(menuLateral, BoxLayout.Y_AXIS));

        tituloMenu = new JLabel();
        tituloMenu.setFont(new Font("Arial", Font.BOLD, 24));
        tituloMenu.setForeground(DOURADO);
        tituloMenu.setHorizontalAlignment(SwingConstants.CENTER);
        tituloMenu.setAlignmentX(Component.LEFT_ALIGNMENT);
        menuLateral.add(tituloMenu);

        menuLateral.add(criarBotaoMenu("Início", "inicio", "inicio"));
        menuLateral.add(Box.createVerticalStrut(ESPACO_ENTRE_BOTOES));
        menuLateral.add(criarBotaoMenu("Colmeias", "colmeias", "colmeias"));
        menuLateral.add(Box.createVerticalStrut(ESPACO_ENTRE_BOTOES));
        menuLateral.add(criarBotaoMenu("Temperatura & Registros", "registros", "temperatura"));

        // Empurra o botão de expandir/recolher para o rodapé do menu
        menuLateral.add(Box.createVerticalGlue());
        botaoAlternarMenu = criarBotaoAlternarMenu();
        menuLateral.add(botaoAlternarMenu);
        menuLateral.add(Box.createVerticalStrut(20));

        atualizarMenu();
        selecionarTela("inicio");

        return menuLateral;
    }

    /** Estilo comum a todos os botões do menu (navegação e alternar). */
    private void estilizarBotaoMenu(JButton botao) {
        botao.setFont(new Font("Arial", Font.BOLD, 15));
        botao.setForeground(DOURADO);
        botao.setBackground(MARROM_ESCURO);
        botao.setHorizontalAlignment(SwingConstants.LEFT);
        botao.setHorizontalTextPosition(SwingConstants.RIGHT);
        botao.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Ocupa toda a largura do menu; o recuo à esquerda mantém o ícone alinhado
        // (e centralizado) no menu recolhido e o texto no mesmo ponto no expandido.
        botao.setMaximumSize(new Dimension(Integer.MAX_VALUE, ALTURA_BOTAO_MENU));
        botao.setPreferredSize(new Dimension(LARGURA_MENU_RECOLHIDO, ALTURA_BOTAO_MENU));
        botao.setBorder(BorderFactory.createEmptyBorder(0, RECUO_ESQUERDO_BOTAO, 0, 0));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        // Com contentAreaFilled(false) o L&F não pinta o fundo; opaque(true) faz o
        // Swing preencher o botão com setBackground, necessário para o item selecionado.
        botao.setContentAreaFilled(false);
        botao.setOpaque(true);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JButton criarBotaoMenu(String texto, String tela, String nomeIcone) {
        JButton botao = new JButton(texto);
        estilizarBotaoMenu(botao);
        botao.setToolTipText(texto);

        botao.addActionListener(e ->
        {
            carregarDadosIniciais();
            cardLayout.show(painelConteudo, tela);
            selecionarTela(tela);
        });

        botoesMenu.put(tela, botao);
        textosMenu.put(tela, texto);
        iconesMenu.put(tela, nomeIcone);
        return botao;
    }

    private JButton criarBotaoAlternarMenu() {
        JButton botao = new JButton();
        estilizarBotaoMenu(botao);

        botao.addActionListener(e ->
        {
            menuExpandido = !menuExpandido;
            atualizarMenu();
        });

        return botao;
    }

    /** Aplica ao menu o visual de expandido (texto) ou recolhido (ícones). */
    private void atualizarMenu() {
        int largura = menuExpandido ? LARGURA_MENU_EXPANDIDO : LARGURA_MENU_RECOLHIDO;
        menuLateral.setPreferredSize(new Dimension(largura, 680));

        // Título: texto quando expandido, ícone de abelha quando recolhido
        if (menuExpandido) {
            tituloMenu.setIcon(null);
            tituloMenu.setText("MonitoriaMELaço");
            tituloMenu.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 10));
        } else {
            tituloMenu.setText("");
            tituloMenu.setIcon(Icones.get("abelha"));
            tituloMenu.setBorder(BorderFactory.createEmptyBorder());
        }
        // Altura fixa nos dois estados: o conteúdo é centralizado verticalmente e
        // o botão "Início" começa sempre na mesma posição.
        tituloMenu.setPreferredSize(new Dimension(largura, ALTURA_TITULO_MENU));
        tituloMenu.setMaximumSize(new Dimension(Integer.MAX_VALUE, ALTURA_TITULO_MENU));

        // Botões de navegação: texto quando expandido, ícone quando recolhido
        for (Map.Entry<String, JButton> entrada : botoesMenu.entrySet()) {
            String tela = entrada.getKey();
            JButton botao = entrada.getValue();

            if (menuExpandido) {
                botao.setIcon(null);
                botao.setText(textosMenu.get(tela));
            } else {
                botao.setText("");
                botao.setIcon(Icones.get(iconesMenu.get(tela)));
            }
        }

        // Botão de alternar: seta para a esquerda (recolher) quando expandido,
        // seta para a direita (expandir) quando recolhido
        botaoAlternarMenu.setIcon(Icones.get(menuExpandido ? "seta_esquerda" : "seta_direita"));
        botaoAlternarMenu.setToolTipText(menuExpandido ? "Recolher menu" : "Expandir menu");

        menuLateral.revalidate();
        menuLateral.repaint();
    }

    /** Destaca no menu o botão da tela atual com MARROM_SELECIONADO. */
    private void selecionarTela(String telaAtual) {
        for (Map.Entry<String, JButton> entrada : botoesMenu.entrySet()) {
            boolean selecionado = entrada.getKey().equals(telaAtual);
            entrada.getValue().setBackground(selecionado ? MARROM_SELECIONADO : MARROM_ESCURO);
        }
    }

    private JPanel criarTelaInicio()
    {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(FUNDO);

        JLabel titulo = new JLabel("Bem-vindo ao MonitoriaMELaço!");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(MARROM_ESCURO);
        titulo.setBorder(BorderFactory.createEmptyBorder(35, 35, 10, 10));
        painel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(15, 15));
        centro.setBackground(FUNDO);
        centro.setBorder(BorderFactory.createEmptyBorder(25, 35, 35, 35));

        // Cartão com a foto: a imagem preenche todo o cartão (recorta o excesso, sem distorcer)
        final BufferedImage foto = carregarImagem(IMAGEM_INICIO);
        JPanel cartao = new JPanel(new BorderLayout())
        {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (foto == null) {
                    return;
                }
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                double escala = Math.max((double) getWidth() / foto.getWidth(),
                        (double) getHeight() / foto.getHeight());
                int largura = (int) Math.ceil(foto.getWidth() * escala);
                int altura = (int) Math.ceil(foto.getHeight() * escala);
                int x = (getWidth() - largura) / 2;
                int y = (getHeight() - altura) / 2;
                g2.drawImage(foto, x, y, largura, altura, null);
                g2.dispose();
            }
        };
        cartao.setBackground(MARROM_ESCURO);
        centro.add(cartao, BorderLayout.CENTER);

        // Rodapé: descrição abaixo do cartão e, em seguida, o resumo da conexão
        JLabel descricao = new JLabel
                (
                        "<html><div style='text-align:center;'>"
                                + "Sistema de monitoramento apícola integrado ao PostgreSQL.<br>"
                                + "Gerencie colmeias e acompanhe temperatura e umidade em tempo real."
                                + "</div></html>",
                        SwingConstants.CENTER
                );
        descricao.setFont(new Font("Arial", Font.PLAIN, 19));
        descricao.setForeground(MARROM_ESCURO);

        lblResumoBanco = new JLabel("Conectando ao banco de dados...", SwingConstants.CENTER);
        lblResumoBanco.setFont(new Font("Arial", Font.BOLD, 16));
        lblResumoBanco.setForeground(MARROM_ESCURO);

        JPanel rodape = new JPanel(new BorderLayout(0, 12));
        rodape.setBackground(FUNDO);
        rodape.add(descricao, BorderLayout.NORTH);
        rodape.add(lblResumoBanco, BorderLayout.SOUTH);
        centro.add(rodape, BorderLayout.SOUTH);

        painel.add(centro, BorderLayout.CENTER);
        return painel;
    }

    /**
     * Carrega uma imagem da pasta "imagens" dentro de src. Primeiro procura no classpath
     * (/imagens/nome) e, se não achar, tenta o caminho src/imagens/nome a partir da
     * pasta do projeto. Retorna null se não encontrar (o cartão fica só com a cor de fundo).
     */
    private BufferedImage carregarImagem(String nomeArquivo) {
        try {
            URL url = getClass().getResource("/" + PASTA_IMAGENS + "/" + nomeArquivo);
            if (url != null) {
                return ImageIO.read(url);
            }
            File arquivo = new File("src" + File.separator + PASTA_IMAGENS, nomeArquivo);
            if (arquivo.exists()) {
                return ImageIO.read(arquivo);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler a imagem " + nomeArquivo + ": " + e.getMessage());
            return null;
        }
        System.err.println("Imagem não encontrada: src/" + PASTA_IMAGENS + "/" + nomeArquivo);
        return null;
    }

    private JPanel criarTelaColmeias() {
        JPanel painel = new JPanel(new BorderLayout(15, 15));
        painel.setBackground(FUNDO);
        painel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("Gerenciamento de Colmeias");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(MARROM_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        // Formulário em duas colunas: campos à esquerda, botões à direita
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BRANCO);
        form.setBorder(BorderFactory.createTitledBorder("Nova / Editar Colmeia"));

        txtIdentificacao = new JTextField(15);
        txtEspecie = new JTextField(15);
        cbStatusColmeia = new JComboBox<>(new String[]{"ATIVA", "MANUTENCAO", "INATIVA"});

        JButton btnCadastrar = estilizarBotao("Cadastrar", DOURADO, Color.BLACK);
        JButton btnAtualizar = estilizarBotao("Atualizar Selecionada", VERDE, BRANCO);
        JButton btnExcluir = estilizarBotao("Excluir Selecionada", new Color(175, 50, 50), BRANCO);

        // Atualizar e Excluir só funcionam com uma colmeia selecionada na tabela
        definirHabilitado(btnAtualizar, false, DICA_SELECIONE_COLMEIA);
        definirHabilitado(btnExcluir, false, DICA_SELECIONE_COLMEIA);

        adicionarColuna(form, criarColunaCampos(
                new String[]{"Identificação:", "Espécie da Abelha:", "Status:"},
                new JComponent[]{txtIdentificacao, txtEspecie, cbStatusColmeia}), 0);
        adicionarColuna(form, criarColunaBotoes(btnCadastrar, btnAtualizar, btnExcluir), 1);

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
            definirHabilitado(btnAtualizar, row >= 0, DICA_SELECIONE_COLMEIA);
            definirHabilitado(btnExcluir, row >= 0, DICA_SELECIONE_COLMEIA);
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
        titulo.setForeground(MARROM_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        // Formulário em três colunas: colmeia | campos de texto | botões
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BRANCO);
        form.setBorder(BorderFactory.createTitledBorder("Nova Medição / Filtro por Colmeia"));

        cbColmeiaRegistro = new JComboBox<>();
        cbColmeiaRegistro.setPreferredSize(new Dimension(130, 26));
        txtTemperatura = new JTextField(10);
        txtUmidade = new JTextField(10);
        txtResponsavel = new JTextField(10);
        txtObservacao = new JTextField(10);

        JButton btnRegistrar = estilizarBotao("Salvar Medição", DOURADO, Color.BLACK);
        JButton btnExcluirReg = estilizarBotao("Excluir Medição Selecionada", new Color(175, 50, 50), BRANCO);

        // Excluir só funciona com uma medição selecionada na tabela
        definirHabilitado(btnExcluirReg, false, DICA_SELECIONE_MEDICAO);

        adicionarColuna(form, criarColunaCampos(
                new String[]{"Colmeia:"},
                new JComponent[]{cbColmeiaRegistro}), 0);
        adicionarColuna(form, criarColunaCampos(
                new String[]{"Temperatura (°C):", "Umidade (%):", "Responsável:", "Observação:"},
                new JComponent[]{txtTemperatura, txtUmidade, txtResponsavel, txtObservacao}), 1);
        adicionarColuna(form, criarColunaBotoes(btnRegistrar, btnExcluirReg), 2);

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

        tabelaRegistros.getSelectionModel().addListSelectionListener(e ->
                definirHabilitado(btnExcluirReg, tabelaRegistros.getSelectedRow() >= 0, DICA_SELECIONE_MEDICAO));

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
        // Guarda as cores originais para restaurá-las ao reabilitar o botão
        btn.putClientProperty("fundoOriginal", fundo);
        btn.putClientProperty("textoOriginal", textoCor);
        return btn;
    }

    /**
     * Habilita ou desabilita o botão e deixa isso visível: desabilitado ele fica cinza,
     * com texto apagado e uma dica explicando o que fazer para habilitá-lo.
     */
    private void definirHabilitado(JButton botao, boolean habilitado, String dicaDesabilitado) {
        Color fundo = (Color) botao.getClientProperty("fundoOriginal");
        Color texto = (Color) botao.getClientProperty("textoOriginal");
        botao.setEnabled(habilitado);
        botao.setBackground(habilitado ? fundo : CINZA_DESABILITADO);
        botao.setForeground(habilitado ? texto : TEXTO_DESABILITADO);
        botao.setToolTipText(habilitado ? null : dicaDesabilitado);
    }

    /** Coluna de rótulos + campos (um por linha), alinhados entre si. */
    private JPanel criarColunaCampos(String[] rotulos, JComponent[] campos) {
        JPanel coluna = new JPanel(new GridBagLayout());
        coluna.setBackground(BRANCO);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        for (int i = 0; i < rotulos.length; i++) {
            gbc.gridy = i;
            gbc.gridx = 0;
            coluna.add(new JLabel(rotulos[i]), gbc);
            gbc.gridx = 1;
            coluna.add(campos[i], gbc);
        }
        return coluna;
    }

    /** Coluna de botões empilhados, todos com a mesma largura. */
    private JPanel criarColunaBotoes(JButton... botoes) {
        JPanel coluna = new JPanel(new GridBagLayout());
        coluna.setBackground(BRANCO);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        for (JButton botao : botoes) {
            coluna.add(botao, gbc);
        }
        return coluna;
    }

    /**
     * Adiciona uma coluna ao formulário. O conteúdo fica centralizado horizontal e
     * verticalmente dentro da sua coluna (um GridBagLayout sem restrições centraliza).
     */
    private void adicionarColuna(JPanel form, JPanel conteudo, int posicao) {
        JPanel centralizador = new JPanel(new GridBagLayout());
        centralizador.setBackground(BRANCO);
        centralizador.add(conteudo);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = posicao;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        form.add(centralizador, gbc);
    }

    private void mostrarErro(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaPrincipal::new);
    }
}