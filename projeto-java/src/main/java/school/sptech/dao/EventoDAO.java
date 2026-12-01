package school.sptech.dao;

import school.sptech.Evento;
import school.sptech.conexao.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {

    public List<Evento> listarTodos() {
        List<Evento> eventos = new ArrayList<>();
        String sql = "SELECT id, nome, descricao, ordem_cronologica, id_filme, id_localidade " +
                     "FROM evento ORDER BY ordem_cronologica";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return eventos;
            try (PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) eventos.add(mapearEvento(resultado));
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar eventos: " + erro.getMessage());
        }
        return eventos;
    }

    public List<Evento> listarPorFilme(Integer idFilme) {
        List<Evento> eventos = new ArrayList<>();
        String sql = "SELECT id, nome, descricao, ordem_cronologica, id_filme, id_localidade " +
                     "FROM evento WHERE id_filme = ? ORDER BY ordem_cronologica";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return eventos;
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, idFilme);
                try (ResultSet resultado = comando.executeQuery()) {
                    while (resultado.next()) eventos.add(mapearEvento(resultado));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar eventos do filme: " + erro.getMessage());
        }
        return eventos;
    }

    protected Evento mapearEvento(ResultSet resultado) throws SQLException {
        int idLocalidadeLido = resultado.getInt("id_localidade");
        Integer idLocalidade = resultado.wasNull() ? null : idLocalidadeLido;
        return new Evento(
                resultado.getInt("id"),
                resultado.getString("nome"),
                resultado.getString("descricao"),
                resultado.getInt("ordem_cronologica"),
                resultado.getInt("id_filme"),
                idLocalidade
        );
    }
}
