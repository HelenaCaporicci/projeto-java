package school.sptech.dao;

import school.sptech.Trilogia;
import school.sptech.conexao.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrilogiaDAO {

    public List<Trilogia> listarTodas() {
        List<Trilogia> trilogias = new ArrayList<>();
        String sql = "SELECT id, nome, descricao FROM trilogia ORDER BY id";

        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return trilogias;
            try (PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    trilogias.add(new Trilogia(
                            resultado.getInt("id"),
                            resultado.getString("nome"),
                            resultado.getString("descricao")
                    ));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar trilogias: " + erro.getMessage());
        }
        return trilogias;
    }
}
