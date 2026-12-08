package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionFactory
{

    private static final String URL_PADRAO = "jdbc:postgresql://ep-lingering-night-b6pzexmk.c-2.sa-east-1.aws.neon.tech/neondb?sslmode=require";
    private static final String USUARIO_PADRAO = "neondb_owner";
    private static final String SENHA_PADRAO = "npg_LNB2WRreFa7g";

    public static Connection getConnection() throws SQLException
    {
        String url = System.getenv("DB_URL");
        String usuario = System.getenv("DB_USER");
        String senha = System.getenv("DB_PASSWORD");

        if (url == null || url.isBlank())
        {
            url = URL_PADRAO;
        }
        if (usuario == null || usuario.isBlank())
        {
            usuario = USUARIO_PADRAO;
        }
        if (senha == null || senha.isBlank())
        {
            senha = SENHA_PADRAO;
        }

        try
        {
            return DriverManager.getConnection(url, usuario, senha);
        }
        catch (SQLException e)
        {
            throw new SQLException("Erro ao conectar com o PostgreSQL (Neon): " + e.getMessage(), e);
        }
    }

    public static void inicializarBanco()
    {
        String sqlColmeias = """
                CREATE TABLE IF NOT EXISTS colmeias 
                (
                    id SERIAL PRIMARY KEY,
                    identificacao VARCHAR(100) NOT NULL,
                    especie_abelha VARCHAR(100),
                    status VARCHAR(30)
                )
                """;

        String sqlRegistros = """
                CREATE TABLE IF NOT EXISTS registros_temperatura 
                (
                    id SERIAL PRIMARY KEY,
                    colmeia_id INT NOT NULL,
                    temperatura DOUBLE PRECISION NOT NULL,
                    umidade DOUBLE PRECISION NOT NULL,
                    responsavel VARCHAR(100),
                    data_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    observacao TEXT,
                    CONSTRAINT fk_registros_colmeia
                        FOREIGN KEY (colmeia_id)
                        REFERENCES colmeias (id)
                        ON DELETE CASCADE,
                    CONSTRAINT chk_temperatura_faixa
                        CHECK (temperatura BETWEEN -20.0 AND 70.0),
                    CONSTRAINT chk_umidade_faixa
                        CHECK (umidade BETWEEN 0.0 AND 100.0)
                )
                """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement())
        {
            stmt.execute(sqlColmeias);
            stmt.execute(sqlRegistros);
        }
        catch (SQLException e)
        {
            System.err.println("Aviso ao inicializar tabelas: " + e.getMessage());
        }
    }
}