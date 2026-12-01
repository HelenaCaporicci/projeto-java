package school.sptech.dao;

import school.sptech.Filme;
import school.sptech.conexao.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmeDAO {

    public List<Filme> listarTodos() {
        List<Filme> filmes = new ArrayList<>();
        String sql = "SELECT id, titulo, ano_lancamento, sinopse, ordem_narrativa, id_trilogia " +
                     "FROM filme ORDER BY ordem_narrativa";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return filmes;
            try (PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) filmes.add(mapearFilme(resultado));
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar filmes: " + erro.getMessage());
        }
        return filmes;
    }

    public List<Filme> listarPorTrilogia(Integer idTrilogia) {
        List<Filme> filmes = new ArrayList<>();
        String sql = "SELECT id, titulo, ano_lancamento, sinopse, ordem_narrativa, id_trilogia " +
                     "FROM filme WHERE id_trilogia = ? ORDER BY ordem_narrativa";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return filmes;
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, idTrilogia);
                try (ResultSet resultado = comando.executeQuery()) {
                    while (resultado.next()) filmes.add(mapearFilme(resultado));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar filmes da trilogia: " + erro.getMessage());
        }
        return filmes;
    }

    public Filme buscarPorId(Integer id) {
        String sql = "SELECT id, titulo, ano_lancamento, sinopse, ordem_narrativa, id_trilogia " +
                     "FROM filme WHERE id = ?";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return null;
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, id);
                try (ResultSet resultado = comando.executeQuery()) {
                    if (resultado.next()) return mapearFilme(resultado);
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao buscar filme: " + erro.getMessage());
        }
        return null;
    }

    private Filme mapearFilme(ResultSet resultado) throws SQLException {
        return new Filme(
                resultado.getInt("id"),
                resultado.getString("titulo"),
                resultado.getInt("ano_lancamento"),
                resultado.getString("sinopse"),
                resultado.getInt("ordem_narrativa"),
                resultado.getInt("id_trilogia")
        );
    }
}
