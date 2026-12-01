package school.sptech;

public class RelacaoPersonagem {

    private Integer id;
    private Integer idPersonagemA;
    private Integer idPersonagemB;
    private String tipoRelacao;
    private String descricao;

    public RelacaoPersonagem(Integer id, Integer idPersonagemA,
                             Integer idPersonagemB, String tipoRelacao,
                             String descricao) {

        this.id = id;
        this.idPersonagemA = idPersonagemA;
        this.idPersonagemB = idPersonagemB;
        this.tipoRelacao = tipoRelacao;
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdPersonagemA() {
        return idPersonagemA;
    }

    public void setIdPersonagemA(Integer idPersonagemA) {
        this.idPersonagemA = idPersonagemA;
    }

    public Integer getIdPersonagemB() {
        return idPersonagemB;
    }

    public void setIdPersonagemB(Integer idPersonagemB) {
        this.idPersonagemB = idPersonagemB;
    }

    public String getTipoRelacao() {
        return tipoRelacao;
    }

    public void setTipoRelacao(String tipoRelacao) {
        this.tipoRelacao = tipoRelacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void exibirRelacao() {
        System.out.println("=== RELAÇÃO ENTRE PERSONAGENS ===");
        System.out.println("Personagem A (ID): " + idPersonagemA);
        System.out.println("Personagem B (ID): " + idPersonagemB);
        System.out.println("Tipo de relação: " + tipoRelacao);
        System.out.println("Descrição: " + descricao);
    }
}

