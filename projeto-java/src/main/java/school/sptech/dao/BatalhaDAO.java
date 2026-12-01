package school.sptech.dao;

import school.sptech.Batalha;
import school.sptech.conexao.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BatalhaDAO {

    public List<Batalha> listarTodas() {
        List<Batalha> batalhas = new ArrayList<>();
        String sql = "SELECT e.id, e.nome, e.descricao, e.ordem_cronologica, " +
                "e.id_filme, e.id_localidade, b.resultado, b.exercitos_envolvidos " +
                "FROM evento e JOIN batalha b ON b.id_evento = e.id " +
                "ORDER BY e.ordem_cronologica";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return batalhas;
            try (PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    int idLocalidadeLido = resultado.getInt("id_localidade");
                    Integer idLocalidade = resultado.wasNull() ? null : idLocalidadeLido;
                    batalhas.add(new Batalha(
                            resultado.getInt("id"),
                            resultado.getString("nome"),
                            resultado.getString("descricao"),
                            resultado.getInt("ordem_cronologica"),
                            resultado.getInt("id_filme"),
                            idLocalidade,
                            resultado.getString("resultado"),
                            resultado.getString("exercitos_envolvidos")
                    ));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar batalhas: " + erro.getMessage());
        }
        return batalhas;
    }
}
