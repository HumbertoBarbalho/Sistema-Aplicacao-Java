package dao;

import connection.ConnectionFactory;
import model.RegistroTemperatura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroTemperaturaDAO
{

    // CREATE (Registrar nova medição)
    public void cadastrar(RegistroTemperatura reg) throws Exception
    {
        if (reg.getTemperatura() < -20 || reg.getTemperatura() > 70)
        {
            throw new IllegalArgumentException("Temperatura fora da faixa válida (-20°C a 70°C).");
        }

        String sql = "INSERT INTO registros_temperatura (colmeia_id, temperatura, umidade, responsavel, observacao) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, reg.getColmeiaId());
            stmt.setDouble(2, reg.getTemperatura());
            stmt.setDouble(3, reg.getUmidade());
            stmt.setString(4, reg.getResponsavel());
            stmt.setString(5, reg.getObservacao());
            stmt.executeUpdate();

        }
        catch (SQLException e)
        {
            throw new Exception("Erro ao salvar registro de temperatura: " + e.getMessage(), e);
        }
    }

    // READ (Listar medições de uma colmeia específica)
    public List<RegistroTemperatura> listarPorColmeia(int colmeiaId) throws Exception
    {
        String sql = "SELECT * FROM registros_temperatura WHERE colmeia_id = ? ORDER BY data_hora DESC";
        List<RegistroTemperatura> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, colmeiaId);

            try (ResultSet rs = stmt.executeQuery())
            {
                while (rs.next())
                {
                    RegistroTemperatura r = new RegistroTemperatura();
                    r.setId(rs.getInt("id"));
                    r.setColmeiaId(rs.getInt("colmeia_id"));
                    r.setTemperatura(rs.getDouble("temperatura"));
                    r.setUmidade(rs.getDouble("umidade"));
                    r.setResponsavel(rs.getString("responsavel"));

                    Timestamp ts = rs.getTimestamp("data_hora");
                    if (ts != null) {
                        r.setDataHora(ts.toLocalDateTime());
                    }

                    r.setObservacao(rs.getString("observacao"));
                    lista.add(r);
                }
            }
            return lista;

        } catch (SQLException e)
        {
            throw new Exception("Erro ao consultar registros de temperatura: " + e.getMessage(), e);
        }
    }

    // UPDATE (Corrigir uma medição ou observação de manutenção)
    public void atualizar(RegistroTemperatura reg) throws Exception
    {
        String sql = "UPDATE registros_temperatura SET temperatura = ?, umidade = ?, responsavel = ?, observacao = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setDouble(1, reg.getTemperatura());
            stmt.setDouble(2, reg.getUmidade());
            stmt.setString(3, reg.getResponsavel());
            stmt.setString(4, reg.getObservacao());
            stmt.setInt(5, reg.getId());
            stmt.executeUpdate();

        } catch (SQLException e)
        {
            throw new Exception("Erro ao atualizar registro: " + e.getMessage(), e);
        }
    }

    // DELETE (Excluir um registro)
    public void excluir(int id) throws Exception
    {
        String sql = "DELETE FROM registros_temperatura WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        }
        catch (SQLException e)
        {
            throw new Exception("Erro ao excluir registro: " + e.getMessage(), e);
        }
    }
}