package dao;

import connection.ConnectionFactory;
import model.Colmeia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ColmeiaDAO
{

    // CREATE (Cadastrar)
    public void cadastrar(Colmeia colmeia) throws Exception
    {
        if (colmeia.getIdentificacao() == null || colmeia.getIdentificacao().isBlank())
        {
            throw new IllegalArgumentException("A identificação da colmeia é obrigatória.");
        }

        String sql = "INSERT INTO colmeias (identificacao, especie_abelha, status) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, colmeia.getIdentificacao());
            stmt.setString(2, colmeia.getEspecieAbelha());
            stmt.setString(3, colmeia.getStatus());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao cadastrar colmeia: " + e.getMessage(), e);
        }
    }

    // READ (Consultar/Listar)
    public List<Colmeia> listarTodas() throws Exception {
        String sql = "SELECT * FROM colmeias ORDER BY id";
        List<Colmeia> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Colmeia c = new Colmeia();
                c.setId(rs.getInt("id"));
                c.setIdentificacao(rs.getString("identificacao"));
                c.setEspecieAbelha(rs.getString("especie_abelha"));
                c.setStatus(rs.getString("status"));
                lista.add(c);
            }
            return lista;

        } catch (SQLException e) {
            throw new Exception("Erro ao listar colmeias: " + e.getMessage(), e);
        }
    }

    // UPDATE (Atualizar)
    public void atualizar(Colmeia colmeia) throws Exception {
        String sql = "UPDATE colmeias SET identificacao = ?, especie_abelha = ?, status = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, colmeia.getIdentificacao());
            stmt.setString(2, colmeia.getEspecieAbelha());
            stmt.setString(3, colmeia.getStatus());
            stmt.setInt(4, colmeia.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao atualizar colmeia: " + e.getMessage(), e);
        }
    }

    // DELETE (Excluir)
    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM colmeias WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao excluir colmeia: " + e.getMessage(), e);
        }
    }
}