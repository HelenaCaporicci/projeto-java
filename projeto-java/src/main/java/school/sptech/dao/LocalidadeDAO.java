package school.sptech.dao;

import school.sptech.Localidade;
import school.sptech.conexao.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LocalidadeDAO {

    public List<Localidade> listarTodas() {
        List<Localidade> localidades = new ArrayList<>();
        String sql = "SELECT id, nome, descricao, regiao FROM localidade ORDER BY nome";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return localidades;
            try (PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    localidades.add(new Localidade(
                            resultado.getInt("id"),
                            resultado.getString("nome"),
                            resultado.getString("descricao"),
                            resultado.getString("regiao")
                    ));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar localidades: " + erro.getMessage());
        }
        return localidades;
    }
}
