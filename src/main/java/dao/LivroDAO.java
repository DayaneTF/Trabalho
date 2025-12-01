package dao;

import database.DatabaseManager;
import models.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class LivroDAO {

    
    //adiciona um novo livro
    public void adicionarLivro(Livro livro) {
        if (!isLivroValido(livro)) {
            JOptionPane.showMessageDialog(null, "Preencha todos os campos obrigatórios.");
            return;
        }

        String sql = "INSERT INTO livros (titulo, autor, genero, quantidade) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getGenero());
            stmt.setInt(4, livro.getQuantidade());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Livro adicionado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao adicionar livro: " + e.getMessage());
        }
    }
//Lista todos os livros
    public List<Livro> listarLivros() {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros";
        try (Connection conn = DatabaseManager.connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Livro livro = new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("genero"),
                        rs.getInt("quantidade")
                );
                livros.add(livro);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar livros: " + e.getMessage());
        }
        return livros;
    }

    //exclui o livro
    public void removerLivro(int id) {
    if (id <= 0) {
        JOptionPane.showMessageDialog(null, "ID inválido.");
        return;
    }

    String sqlDelete = "DELETE FROM livros WHERE id = ?";

    try (Connection conn = DatabaseManager.connect();
         PreparedStatement stmtDelete = conn.prepareStatement(sqlDelete)) {

        stmtDelete.setInt(1, id);
        int linhas = stmtDelete.executeUpdate();

        if (linhas > 0) {
            JOptionPane.showMessageDialog(null, "Livro removido com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Nenhum livro encontrado com esse ID.");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao remover livro: " + e.getMessage());
    }
}

    
    
    //atualiza o livro
    public void atualizarLivro(Livro livro) {

    
    Livro atual = buscarLivroPorId(livro.getId());
    if (atual == null) {
        JOptionPane.showMessageDialog(null, "Livro não encontrado.");
        return;
    }

    
    String novoTitulo = (livro.getTitulo() == null || livro.getTitulo().trim().isEmpty())
            ? atual.getTitulo()
            : livro.getTitulo();

    String novoAutor = (livro.getAutor() == null || livro.getAutor().trim().isEmpty())
            ? atual.getAutor()
            : livro.getAutor();

    String novoGenero = (livro.getGenero() == null || livro.getGenero().trim().isEmpty())
            ? atual.getGenero()
            : livro.getGenero();

    int novaQuantidade = (livro.getQuantidade() <= 0)
            ? atual.getQuantidade()
            : livro.getQuantidade();

    
    String sql = "UPDATE livros SET titulo = ?, autor = ?, genero = ?, quantidade = ? WHERE id = ?";

    try (Connection conn = DatabaseManager.connect();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, novoTitulo);
        stmt.setString(2, novoAutor);
        stmt.setString(3, novoGenero);
        stmt.setInt(4, novaQuantidade);
        stmt.setInt(5, livro.getId());

        stmt.executeUpdate();
        JOptionPane.showMessageDialog(null, "Livro atualizado com sucesso!");

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao atualizar livro: " + e.getMessage());
    }
}

    
    
    
//lista todos os livros disponíveis
    public List<Livro> listarLivrosDisponiveis() {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros WHERE quantidade > 0";
        try (Connection conn = DatabaseManager.connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Livro livro = new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("genero"),
                        rs.getInt("quantidade")
                );
                livros.add(livro);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar livros disponíveis: " + e.getMessage());
        }
        return livros;
    }
//verifica se o livro escolhido é válido
    private boolean isLivroValido(Livro livro) {
        return livro != null &&
                livro.getTitulo() != null && !livro.getTitulo().trim().isEmpty() &&
                livro.getAutor() != null && !livro.getAutor().trim().isEmpty() &&
                livro.getGenero() != null && !livro.getGenero().trim().isEmpty() &&
                livro.getQuantidade() >= 0;
    }

    
       public Livro buscarLivroPorId(int id) {
    String sql = "SELECT * FROM livros WHERE id = ?";
    Livro livro = null;

    try (Connection conn = DatabaseManager.connect();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            livro = new Livro();
            livro.setId(rs.getInt("id"));
            livro.setTitulo(rs.getString("titulo"));
            livro.setAutor(rs.getString("autor"));
            livro.setGenero(rs.getString("genero"));
            livro.setQuantidade(rs.getInt("quantidade"));
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao buscar livro: " + e.getMessage());
    }

    return livro;
}
    }

