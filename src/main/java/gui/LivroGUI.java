package gui;

import dao.LivroDAO;
import models.Livro;

import javax.swing.*;
import java.awt.*;

public class LivroGUI extends JFrame {
//esta classe é o GUI dos livros
    private LivroDAO livroDAO;
    private JTextField txtId;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtGenero;
    private JTextField txtQuantidade;

    public LivroGUI() {
        setTitle("Gerenciamento de Livros");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel principal com gradiente
        JPanel panelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(0, 0, 0); 
                Color color2 = Color.LIGHT_GRAY;
                GradientPaint gradiente = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gradiente);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelPrincipal.setLayout(new BorderLayout());

        // Título
        JLabel titulo = new JLabel("Gerenciamento de Livros", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(new Color(255, 255, 255)); 
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Painel de formulário
        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 10, 10));
        panelFormulario.setOpaque(false); // Transparente para mostrar o gradiente
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        txtId = criarCampoTexto("ID");
        txtTitulo = criarCampoTexto("Título");
        txtAutor = criarCampoTexto("Autor");
        txtGenero = criarCampoTexto("Gênero");
        txtQuantidade = criarCampoTexto("Quantidade");

        JLabel lbId = new JLabel("ID:", SwingConstants.RIGHT);
        lbId.setForeground(Color.WHITE);
        panelFormulario.add(lbId);
        panelFormulario.add(txtId);

        JLabel lbTitulo = new JLabel("Título:", SwingConstants.RIGHT);
        lbTitulo.setForeground(Color.WHITE);
        panelFormulario.add(lbTitulo);
        panelFormulario.add(txtTitulo);

        JLabel lbAutor = new JLabel("Autor:", SwingConstants.RIGHT);
        lbAutor.setForeground(Color.WHITE);
        panelFormulario.add(lbAutor);
        panelFormulario.add(txtAutor);

        JLabel lbGenero = new JLabel("Gênero:", SwingConstants.RIGHT);
        lbGenero.setForeground(Color.WHITE);
        panelFormulario.add(lbGenero);
        panelFormulario.add(txtGenero);

        JLabel lbQtd = new JLabel("Quantidade:", SwingConstants.RIGHT);
        lbQtd.setForeground(Color.WHITE);
        panelFormulario.add(lbQtd);
        panelFormulario.add(txtQuantidade);

        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        // Painel de botões
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panelBotoes.setOpaque(false); // Transparente para mostrar o gradiente
        JButton btnAdicionar = criarBotao("Adicionar Livro", "");
        JButton btnAtualizar = criarBotao("Atualizar Livro", "");
        JButton btnRemover = criarBotao("Excluir Livro", "");

        panelBotoes.add(btnAdicionar);
        panelBotoes.add(btnAtualizar);
        panelBotoes.add(btnRemover);

        panelPrincipal.add(panelBotoes, BorderLayout.SOUTH);

        // Adiciona ações aos botões
        livroDAO = new LivroDAO();
        btnAdicionar.addActionListener(e -> adicionarLivro());
        btnAtualizar.addActionListener(e -> atualizarLivro());
        btnRemover.addActionListener(e -> removerLivro());

        add(panelPrincipal);
        setVisible(true);
    }

    private JTextField criarCampoTexto(String dica) {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(192, 192, 192), 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        campo.setToolTipText(dica);
        return campo;
    }

    private JButton criarBotao(String texto, String icone) {
        JButton botao = new JButton(icone + " " + texto);
        botao.setFont(new Font("Arial", Font.BOLD, 16));
        botao.setForeground(Color.BLACK);
        botao.setBackground(new Color(192, 192, 192)); 
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 2)); 
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setPreferredSize(new Dimension(180, 40));
        return botao;
    }

    private void adicionarLivro() {
        try {
            Livro livro = new Livro();
            livro.setTitulo(txtTitulo.getText());
            livro.setAutor(txtAutor.getText());
            livro.setGenero(txtGenero.getText());
            livro.setQuantidade(Integer.parseInt(txtQuantidade.getText()));
            livroDAO.adicionarLivro(livro);
            JOptionPane.showMessageDialog(this, "Livro adicionado com sucesso!");
            limparCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantidade inválida!");
        }
    }

   
    private void atualizarLivro() {
    try {
        int id = Integer.parseInt(txtId.getText());

       
        Livro livroAtual = livroDAO.buscarLivroPorId(id);

        if (livroAtual == null) {
            JOptionPane.showMessageDialog(this, "Livro não encontrado!");
            return;
        }

        
        String titulo = txtTitulo.getText().trim().isEmpty()
                ? livroAtual.getTitulo()
                : txtTitulo.getText();

        String autor = txtAutor.getText().trim().isEmpty()
                ? livroAtual.getAutor()
                : txtAutor.getText();

        String genero = txtGenero.getText().trim().isEmpty()
                ? livroAtual.getGenero()
                : txtGenero.getText();

        int quantidade = txtQuantidade.getText().trim().isEmpty()
                ? livroAtual.getQuantidade()
                : Integer.parseInt(txtQuantidade.getText());

        
        Livro livro = new Livro();
        livro.setId(id);
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setGenero(genero);
        livro.setQuantidade(quantidade);

        
        livroDAO.atualizarLivro(livro);

        JOptionPane.showMessageDialog(this, "Livro atualizado com sucesso!");
        limparCampos(); 

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + ex.getMessage());
    }
}

    
    private void removerLivro() {
    if (txtId.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Insira o ID do livro para remover.");
        return;
    }

    try {
        int id = Integer.parseInt(txtId.getText());
        livroDAO.removerLivro(id); 
        limparCampos();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "ID inválido.");
    }
}

    private void limparCampos() {
        txtId.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtGenero.setText("");
        txtQuantidade.setText("");
    }
}
