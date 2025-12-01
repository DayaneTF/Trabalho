package dao;

import database.DatabaseManager;
import models.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioDAO {

    // Adiciona um novo usuário
    public void adicionarUsuario(Usuario usuario) {
        String sql = "INSERT INTO Usuarios (nome, telefone, email) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseManager.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getTelefone());
            stmt.setString(3, usuario.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao adicionar Usuario: " + e.getMessage());
        }
    }

    // Retorna uma lista de todos os usuários
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM Usuarios";
        try (Connection conn = DatabaseManager.connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Usuario usuario = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("email")
                );
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar usuários: " + e.getMessage());
        }
        return usuarios;
    }

  
    //remove o usuario pelo ID
    public void removerUsuario(int id) {
    if (id <= 0) {
        JOptionPane.showMessageDialog(null, "ID inválido.");
        return;
    }

    String sql = "DELETE FROM usuarios WHERE id = ?";

    try (Connection conn = DatabaseManager.connect();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, id);

        int linhas = stmt.executeUpdate();

        if (linhas > 0) {
            JOptionPane.showMessageDialog(null, "Usuário removido com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Nenhum usuário encontrado com esse ID.");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao remover usuário: " + e.getMessage());
    }
}

    
    //atualiza as infos de um usuário
    public void atualizarUsuario(Usuario usuario) {

    String sqlSelect = "SELECT nome, telefone, email FROM usuarios WHERE id = ?";
    String sqlUpdate = "UPDATE usuarios SET nome = ?, telefone = ?, email = ? WHERE id = ?";

    try (Connection conn = DatabaseManager.connect();
         PreparedStatement stmtSelect = conn.prepareStatement(sqlSelect)) {

        stmtSelect.setInt(1, usuario.getId());
        ResultSet rs = stmtSelect.executeQuery();

        if (!rs.next()) {
            System.out.println("Usuário não encontrado.");
            return;
        }
        
        
        String nomeAtual = rs.getString("nome");
        String telefoneAtual = rs.getString("telefone");
        String emailAtual = rs.getString("email");

        String novoNome = (usuario.getNome() == null || usuario.getNome().trim().isEmpty())
                ? nomeAtual : usuario.getNome();

        String novoTelefone = (usuario.getTelefone() == null || usuario.getTelefone().trim().isEmpty())
                ? telefoneAtual : usuario.getTelefone();

        String novoEmail = (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty())
                ? emailAtual : usuario.getEmail();

       
        try (PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate)) {
            stmtUpdate.setString(1, novoNome);
            stmtUpdate.setString(2, novoTelefone);
            stmtUpdate.setString(3, novoEmail);
            stmtUpdate.setInt(4, usuario.getId());
            stmtUpdate.executeUpdate();
        }

        System.out.println("Usuário atualizado com sucesso!");

    } catch (SQLException e) {
        System.out.println("Erro ao atualizar usuário: " + e.getMessage());
    }
}
    
//lista todos os usuarios disponíveis
    public List<Usuario> listarUsuariosDisponiveis() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try (Connection conn = DatabaseManager.connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Usuario usuario = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("email")
                );
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar livros disponíveis: " + e.getMessage());
        }
        return usuarios;
    }
}
