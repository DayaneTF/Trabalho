package gui;

import dao.UsuarioDAO;
import models.Usuario;

import javax.swing.*;
import java.awt.*;

public class UsuarioGUI extends JFrame {

    //esta classe é o GUI dos Usuários
    private UsuarioDAO usuarioDAO;
    private JTextField txtId, txtNome, txtTelefone, txtEmail;

    public UsuarioGUI() {
        setTitle("Gerenciamento de Usuários");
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
        JLabel titulo = new JLabel("Gerenciamento de Usuários", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(255, 255, 255)); 
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Painel central para campos de entrada
        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        panelCampos.setOpaque(false);
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        txtId = criarCampoTexto("ID:");
        txtNome = criarCampoTexto("Nome:");
        txtTelefone = criarCampoTexto("Telefone:");
        txtEmail = criarCampoTexto("E-mail:");

        JLabel lbId = new JLabel("ID:", SwingConstants.RIGHT);
        lbId.setForeground(Color.WHITE);
        panelCampos.add(lbId);
        panelCampos.add(txtId);

        JLabel lbNome = new JLabel("Nome:", SwingConstants.RIGHT);
        lbNome.setForeground(Color.WHITE);
        panelCampos.add(lbNome);
        panelCampos.add(txtNome);

        JLabel lbTelefone = new JLabel("Telefone:", SwingConstants.RIGHT);
        lbTelefone.setForeground(Color.WHITE);
        panelCampos.add(lbTelefone);
        panelCampos.add(txtTelefone);

        JLabel lbEmail = new JLabel("E-mail:", SwingConstants.RIGHT);
        lbEmail.setForeground(Color.WHITE);
        panelCampos.add(lbEmail);
        panelCampos.add(txtEmail);


        panelPrincipal.add(panelCampos, BorderLayout.CENTER);

        // Painel inferior com botões
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panelBotoes.setOpaque(false);

        JButton btnAdicionar = criarBotao("Adicionar", "");
        JButton btnAtualizar = criarBotao("Atualizar", "");
        JButton btnRemover = criarBotao("Remover", "");

        panelBotoes.add(btnAdicionar);
        panelBotoes.add(btnAtualizar);
        panelBotoes.add(btnRemover);

        panelPrincipal.add(panelBotoes, BorderLayout.SOUTH);

        // Adiciona ações aos botões
        usuarioDAO = new UsuarioDAO();

        btnAdicionar.addActionListener(e -> adicionarUsuario());
        btnAtualizar.addActionListener(e -> atualizarUsuario());
        btnRemover.addActionListener(e -> removerUsuario());

        add(panelPrincipal);
        setVisible(true);
    }

    private JTextField criarCampoTexto(String label) {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Arial", Font.PLAIN, 16));
        campo.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 2)); 
        campo.setForeground(new Color(80, 50, 80)); // Texto escuro
        campo.setBackground(Color.WHITE);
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

    private void adicionarUsuario() {
        try {
            Usuario usuario = new Usuario();
            usuario.setNome(txtNome.getText());
            usuario.setTelefone(txtTelefone.getText());
            usuario.setEmail(txtEmail.getText());

            usuarioDAO.adicionarUsuario(usuario);
            JOptionPane.showMessageDialog(this, "Usuário adicionado com sucesso!");
            limparCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao adicionar usuário: " + e.getMessage());
        }
    }

   
    private void atualizarUsuario() {
    try {
        Usuario usuario = new Usuario();

        
        usuario.setId(Integer.parseInt(txtId.getText()));

        usuario.setNome(txtNome.getText());
        usuario.setTelefone(txtTelefone.getText());
        usuario.setEmail(txtEmail.getText());

        usuarioDAO.atualizarUsuario(usuario);

        JOptionPane.showMessageDialog(this, "Usuário atualizado com sucesso!");
        limparCampos();

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "ID inválido! Digite um número.");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Erro ao atualizar usuário: " + e.getMessage());
    }
}


    private void removerUsuario() {
    if (txtId.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Insira o ID para remover.");
        return;
    }
    
    try {
        int id = Integer.parseInt(txtId.getText());
        usuarioDAO.removerUsuario(id);
        limparCampos();
        
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "ID inválido.");
    }
}

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
    }
}
