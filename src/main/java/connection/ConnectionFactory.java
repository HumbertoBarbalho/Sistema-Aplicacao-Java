package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory
{
    // Altere 'nome_do_banco' e 'sua_senha' conforme a configuração do PostgreSQL de vocês
    private static final String URL = "jdbc:postgresql://localhost:5432/nome_do_banco";
    private static final String USER = "postgres";
    private static final String PASSWORD = "sua_senha";

    public static Connection getConnection() throws SQLException
    {
        try
        {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        catch (SQLException e)
        {
            throw new SQLException("Erro ao conectar com o PostgreSQL: " + e.getMessage(), e);
        }
    }
}
