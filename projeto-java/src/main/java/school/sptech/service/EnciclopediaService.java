
package school.sptech.service;

import school.sptech.*;
import school.sptech.dao.*;

import java.util.List;

public class EnciclopediaService {

    private final TrilogiaDAO trilogiaDAO = new TrilogiaDAO();
    private final FilmeDAO filmeDAO = new FilmeDAO();
    private final PersonagemDAO personagemDAO = new PersonagemDAO();
    private final EventoDAO eventoDAO = new EventoDAO();
    private final BatalhaDAO batalhaDAO = new BatalhaDAO();
    private final LocalidadeDAO localidadeDAO = new LocalidadeDAO();
    private final ArtefatoDAO artefatoDAO = new ArtefatoDAO();
    private final RelacaoPersonagemDAO relacaoDAO =
            new RelacaoPersonagemDAO();

    // CONSULTAS DE TRILOGIAS

    public List<Trilogia> listarTrilogias() {
        return trilogiaDAO.listarTodas();
    }

    // CONSULTAS DE FILMES

    public List<Filme> listarFilmes() {
        return filmeDAO.listarTodos();
    }

    public List<Filme> listarFilmesPorTrilogia(Integer idTrilogia) {
        return filmeDAO.listarPorTrilogia(idTrilogia);
    }

    public Filme buscarFilme(Integer id) {
        return filmeDAO.buscarPorId(id);
    }

    // CONSULTAS DE PERSONAGENS

    public List<Personagem> listarPersonagens() {
        return personagemDAO.listarTodos();
    }

    public Personagem buscarPersonagem(Integer id) {
        return personagemDAO.buscarPorId(id);
    }

    public List<Personagem> listarPersonagensPorFilme(Integer idFilme) {
        return personagemDAO.listarPorFilme(idFilme);
    }

    // CONSULTAS DE EVENTOS

    public List<Evento> listarEventos() {
        return eventoDAO.listarTodos();
    }

    public List<Evento> listarEventosPorFilme(Integer idFilme) {
        return eventoDAO.listarPorFilme(idFilme);
    }

    // CONSULTAS DE BATALHAS

    public List<Batalha> listarBatalhas() {
        return batalhaDAO.listarTodas();
    }

    // CONSULTAS DE LOCALIDADES

    public List<Localidade> listarLocalidades() {
        return localidadeDAO.listarTodas();
    }

    // CONSULTAS DE ARTEFATOS

    public List<Artefato> listarArtefatos() {
        return artefatoDAO.listarTodos();
    }

    public List<Artefato> listarArtefatosPorPersonagem(
            Integer idPersonagem) {

        return artefatoDAO.listarPorPersonagem(idPersonagem);
    }

    // CONSULTAS DE RELAÇÕES ENTRE PERSONAGENS

    public List<RelacaoPersonagem> listarRelacoes() {
        return relacaoDAO.listarTodas();
    }

    public List<RelacaoPersonagem> listarRelacoesPorPersonagem(
            Integer idPersonagem) {

        return relacaoDAO.listarPorPersonagem(idPersonagem);
    }
}
