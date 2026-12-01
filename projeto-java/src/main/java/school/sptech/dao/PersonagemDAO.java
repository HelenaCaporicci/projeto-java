package school.sptech.dao;

import school.sptech.*;
import school.sptech.conexao.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonagemDAO {

    public List<Personagem> listarTodos() {
        List<Personagem> personagens = new ArrayList<>();
        String sql = "SELECT p.id, p.nome, p.descricao, p.origem, p.historia, p.tipo, " +
                "h.caracteristica, hu.reino, e.habilidade, a.especialidade, m.ordem " +
                "FROM personagem p " +
                "LEFT JOIN hobbit h ON h.id_personagem = p.id " +
                "LEFT JOIN humano hu ON hu.id_personagem = p.id " +
                "LEFT JOIN elfo e ON e.id_personagem = p.id " +
                "LEFT JOIN anao a ON a.id_personagem = p.id " +
                "LEFT JOIN maia m ON m.id_personagem = p.id " +
                "ORDER BY p.nome";

        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return personagens;
            try (PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) personagens.add(mapearPersonagem(resultado));
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar personagens: " + erro.getMessage());
        }
        return personagens;
    }

    public Personagem buscarPorId(Integer id) {
        String sql = "SELECT p.id, p.nome, p.descricao, p.origem, p.historia, p.tipo, " +
                "h.caracteristica, hu.reino, e.habilidade, a.especialidade, m.ordem " +
                "FROM personagem p " +
                "LEFT JOIN hobbit h ON h.id_personagem = p.id " +
                "LEFT JOIN humano hu ON hu.id_personagem = p.id " +
                "LEFT JOIN elfo e ON e.id_personagem = p.id " +
                "LEFT JOIN anao a ON a.id_personagem = p.id " +
                "LEFT JOIN maia m ON m.id_personagem = p.id " +
                "WHERE p.id = ?";

        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return null;
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, id);
                try (ResultSet resultado = comando.executeQuery()) {
                    if (resultado.next()) return mapearPersonagem(resultado);
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao buscar personagem: " + erro.getMessage());
        }
        return null;
    }

    public List<Personagem> listarPorFilme(Integer idFilme) {
        List<Personagem> personagens = new ArrayList<>();
        String sql = "SELECT p.id, p.nome, p.descricao, p.origem, p.historia, p.tipo, " +
                "h.caracteristica, hu.reino, e.habilidade, a.especialidade, m.ordem " +
                "FROM personagem p " +
                "JOIN personagem_filme pf ON pf.id_personagem = p.id " +
                "LEFT JOIN hobbit h ON h.id_personagem = p.id " +
                "LEFT JOIN humano hu ON hu.id_personagem = p.id " +
                "LEFT JOIN elfo e ON e.id_personagem = p.id " +
                "LEFT JOIN anao a ON a.id_personagem = p.id " +
                "LEFT JOIN maia m ON m.id_personagem = p.id " +
                "WHERE pf.id_filme = ? ORDER BY p.nome";

        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return personagens;
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, idFilme);
                try (ResultSet resultado = comando.executeQuery()) {
                    while (resultado.next()) personagens.add(mapearPersonagem(resultado));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar personagens do filme: " + erro.getMessage());
        }
        return personagens;
    }

    private Personagem mapearPersonagem(ResultSet resultado) throws SQLException {
        Integer id = resultado.getInt("id");
        String nome = resultado.getString("nome");
        String descricao = resultado.getString("descricao");
        String origem = resultado.getString("origem");
        String historia = resultado.getString("historia");
        String tipo = resultado.getString("tipo").toUpperCase();

        switch (tipo) {
            case "HOBBIT":
                return new Hobbit(id, nome, descricao, origem, historia,
                        resultado.getString("caracteristica"));
            case "HUMANO":
                return new Humano(id, nome, descricao, origem, historia,
                        resultado.getString("reino"));
            case "ELFO":
                return new Elfo(id, nome, descricao, origem, historia,
                        resultado.getString("habilidade"));
            case "ANAO":
            case "ANÃO":
                return new Anao(id, nome, descricao, origem, historia,
                        resultado.getString("especialidade"));
            case "MAIA":
                return new Maia(id, nome, descricao, origem, historia,
                        resultado.getString("ordem"));
            default:
                throw new SQLException("Tipo de personagem desconhecido: " + tipo);
        }
    }
}
