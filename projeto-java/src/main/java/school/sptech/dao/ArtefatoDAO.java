package school.sptech.dao;

import school.sptech.Artefato;
import school.sptech.conexao.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArtefatoDAO {

    public List<Artefato> listarTodos() {
        List<Artefato> artefatos = new ArrayList<>();
        String sql = "SELECT id, nome, descricao, poder FROM artefato ORDER BY nome";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return artefatos;
            try (PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    artefatos.add(new Artefato(
                            resultado.getInt("id"),
                            resultado.getString("nome"),
                            resultado.getString("descricao"),
                            resultado.getString("poder")
                    ));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar artefatos: " + erro.getMessage());
        }
        return artefatos;
    }

    public List<Artefato> listarPorPersonagem(Integer idPersonagem) {
        List<Artefato> artefatos = new ArrayList<>();
        String sql = "SELECT a.id, a.nome, a.descricao, a.poder " +
                "FROM artefato a JOIN personagem_artefato pa ON pa.id_artefato = a.id " +
                "WHERE pa.id_personagem = ? ORDER BY a.nome";
        try (Connection conexao = ConexaoBanco.conectar()) {
            if (conexao == null) return artefatos;
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setInt(1, idPersonagem);
                try (ResultSet resultado = comando.executeQuery()) {
                    while (resultado.next()) {
                        artefatos.add(new Artefato(
                                resultado.getInt("id"),
                                resultado.getString("nome"),
                                resultado.getString("descricao"),
                                resultado.getString("poder")
                        ));
                    }
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar artefatos do personagem: " + erro.getMessage());
        }
        return artefatos;
    }
}
