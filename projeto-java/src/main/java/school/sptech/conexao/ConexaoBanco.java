package school.sptech.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private static final String URL =
            "jdbc:mysql://localhost:3306/SenhorDosAneis";

    private static final String USUARIO = "root";

    private static final String SENHA = "Lole@230701";

    public static Connection conectar() {

        try {
            Connection conexao = DriverManager.getConnection(
                    URL, USUARIO, SENHA
            );

            System.out.println("Conexão com o banco realizada!");

            return conexao;

        } catch (SQLException erro) {

            System.out.println("Erro ao conectar com o banco de dados.");
            erro.printStackTrace();

            return null;
        }
    }
}

