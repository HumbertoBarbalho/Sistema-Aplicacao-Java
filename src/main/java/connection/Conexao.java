package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL_PADRAO = "jdbc:postgresql://localhost:5432/apisens";
    private static final String USUARIO_PADRAO = "postgres";
    private static final String SENHA_PADRAO = "sua_senha_do_postgres";

    public static Connection conectar() throws SQLException {
        String url = System.getenv("DB_URL");
        String usuario = System.getenv("DB_USER");
        String senha = System.getenv("DB_PASSWORD");

        if (url == null || url.isBlank()) {
            url = URL_PADRAO;
        }

        if (usuario == null || usuario.isBlank()) {
            usuario = USUARIO_PADRAO;
        }

        if (senha == null || senha.isBlank()) {
            senha = SENHA_PADRAO;
        }

        return DriverManager.getConnection(url, usuario, senha);
    }
}