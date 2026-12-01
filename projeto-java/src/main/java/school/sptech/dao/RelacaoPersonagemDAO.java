package school.sptech.dao;

import school.sptech.RelacaoPersonagem;
import school.sptech.conexao.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RelacaoPersonagemDAO {

    public List<RelacaoPersonagem> listarTodas() {
        List<RelacaoPersonagem> relacoes = new ArrayList<>();
        String sql = "SELECT id, id_personagem_a, id_personagem_b, tipo_relacao, descricao " +
                     "FROM relacao_personagem ORDER BY id";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return relacoes;
            try (PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    relacoes.add(new RelacaoPersonagem(
                            resultado.getInt("id"),
                            resultado.getInt("id_personagem_a"),
                            resultado.getInt("id_personagem_b"),
                            resultado.getString("tipo_relacao"),
                            resultado.getString("descricao")
                    ));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar relações: " + erro.getMessage());
        }
        return relacoes;
    }

    public List<RelacaoPersonagem> listarPorPersonagem(Integer idPersonagem) {
        List<RelacaoPersonagem> relacoes = new ArrayList<>();
        String sql = "SELECT id, id_personagem_a, id_personagem_b, tipo_relacao, descricao " +
                "FROM relacao_personagem " +
                "WHERE id_personagem_a = ? OR id_personagem_b = ? ORDER BY id";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return relacoes;
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, idPersonagem);
                comando.setInt(2, idPersonagem);
                try (ResultSet resultado = comando.executeQuery()) {
                    while (resultado.next()) {
                        relacoes.add(new RelacaoPersonagem(
                                resultado.getInt("id"),
                                resultado.getInt("id_personagem_a"),
                                resultado.getInt("id_personagem_b"),
                                resultado.getString("tipo_relacao"),
                                resultado.getString("descricao")
                        ));
                    }
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar relações do personagem: " + erro.getMessage());
        }
        return relacoes;
    }
}
