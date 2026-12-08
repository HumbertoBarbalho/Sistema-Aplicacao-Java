
package view;

// Importações necessárias para criar a interface gráfica
import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    // Cores principais do sistema
    private final Color VERDE_ESCURO = new Color(23, 75, 55);
    private final Color DOURADO = new Color(225, 185, 75);
    private final Color FUNDO = new Color(245, 245, 239);
    private final Color BRANCO = Color.WHITE;

    // Painel onde o conteúdo das telas será exibido
    private JPanel painelConteudo;

    // Gerenciador que permite trocar de tela
    private CardLayout cardLayout;

    // Construtor da janela principal
    public TelaPrincipal() {

        // Configurações da janela
        setTitle("MonitoriaMELaço");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Adiciona o menu lateral
        add(criarMenuLateral(), BorderLayout.WEST);

        // Cria o painel principal de conteúdo
        cardLayout = new CardLayout();
        painelConteudo = new JPanel(cardLayout);
        painelConteudo.setBackground(FUNDO);

        // Adiciona as telas ao sistema
        painelConteudo.add(criarTelaInicio(), "inicio");
        painelConteudo.add(criarTelaSimples("Colmeias"), "colmeias");
        painelConteudo.add(criarTelaSimples("Temperatura"), "temperatura");
        painelConteudo.add(criarTelaSimples("Registros"), "registros");

        // Adiciona o conteúdo à janela
        add(painelConteudo, BorderLayout.CENTER);

        // Exibe a tela inicial
        cardLayout.show(painelConteudo, "inicio");

        // Torna a janela visível
        setVisible(true);
    }

    // Cria o menu lateral
    private JPanel criarMenuLateral() {

        JPanel menu = new JPanel();
        menu.setBackground(VERDE_ESCURO);
        menu.setPreferredSize(new Dimension(220, 650));
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        // Nome do sistema
        JLabel titulo = new JLabel("MonitoriaMELaço");
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setForeground(DOURADO);
        titulo.setBorder(BorderFactory.createEmptyBorder(35, 15, 40, 10));

        menu.add(titulo);

        // Opções do menu
        menu.add(criarBotaoMenu("Início", "inicio"));
        menu.add(Box.createVerticalStrut(12));

        menu.add(criarBotaoMenu("Colmeias", "colmeias"));
        menu.add(Box.createVerticalStrut(12));

        menu.add(criarBotaoMenu("Temperatura", "temperatura"));
        menu.add(Box.createVerticalStrut(12));

        menu.add(criarBotaoMenu("Registros", "registros"));

        return menu;
    }

    // Cria os botões do menu
    private JButton criarBotaoMenu(String texto, String tela) {

        JButton botao = new JButton(texto);

        botao.setFont(new Font("Arial", Font.PLAIN, 16));
        botao.setForeground(BRANCO);
        botao.setBackground(VERDE_ESCURO);

        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(190, 45));

        // Remove a aparência padrão da borda
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);

        // Quando clicado, troca a tela exibida
        botao.addActionListener(e -> {
            cardLayout.show(painelConteudo, tela);
        });

        return botao;
    }

    // Cria a tela inicial
    private JPanel criarTelaInicio() {

        JPanel painel = new JPanel();
        painel.setBackground(FUNDO);
        painel.setLayout(new BorderLayout());

        // Cabeçalho
        JLabel titulo = new JLabel("Bem-vindo ao MonitoriaMELaço!");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(VERDE_ESCURO);
        titulo.setBorder(BorderFactory.createEmptyBorder(35, 35, 10, 10));

        painel.add(titulo, BorderLayout.NORTH);

        // Área central
        JPanel centro = new JPanel();
        centro.setBackground(FUNDO);
        centro.setLayout(new GridLayout(2, 1, 15, 15));
        centro.setBorder(BorderFactory.createEmptyBorder(25, 35, 35, 35));

        JLabel descricao = new JLabel(
                "<html><div style='text-align:center;'>"
                        + "Sistema de monitoramento de colmeias.<br>"
                        + "Acompanhe informações e registros das suas colmeias."
                        + "</div></html>",
                SwingConstants.CENTER
        );

        descricao.setFont(new Font("Arial", Font.PLAIN, 19));
        descricao.setForeground(VERDE_ESCURO);

        // Cartão de apresentação
        JPanel cartao = new JPanel(new BorderLayout());
        cartao.setBackground(BRANCO);
        cartao.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        cartao.add(descricao, BorderLayout.CENTER);

        centro.add(cartao);

        // Mensagem inferior
        JLabel mensagem = new JLabel(
                "MonitoriaMELaço - Monitoramento e controle de colmeias",
                SwingConstants.CENTER
        );

        mensagem.setFont(new Font("Arial", Font.PLAIN, 14));
        mensagem.setForeground(VERDE_ESCURO);

        centro.add(mensagem);

        painel.add(centro, BorderLayout.CENTER);

        return painel;
    }

    // Cria telas provisórias para as outras opções
    private JPanel criarTelaSimples(String nomeTela) {

        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(FUNDO);

        JLabel titulo = new JLabel(nomeTela);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(VERDE_ESCURO);
        titulo.setBorder(BorderFactory.createEmptyBorder(35, 35, 10, 10));

        painel.add(titulo, BorderLayout.NORTH);

        JLabel mensagem = new JLabel(
                "Área de " + nomeTela + " em desenvolvimento.",
                SwingConstants.CENTER
        );

        mensagem.setFont(new Font("Arial", Font.PLAIN, 20));
        mensagem.setForeground(VERDE_ESCURO);

        painel.add(mensagem, BorderLayout.CENTER);

        return painel;
    }

    // Inicia o sistema
    public static void main(String[] args) {

        // Inicia a interface na fila de eventos do Swing
        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal();
        });
    }
}
