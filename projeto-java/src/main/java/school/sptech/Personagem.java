package school.sptech;

public abstract class Personagem {

    private Integer id;
    private String nome;
    private String descricao;
    private String origem;
    private String historia;

    public Personagem(Integer id, String nome, String descricao,
                      String origem, String historia) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.origem = origem;
        this.historia = historia;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getHistoria() {
        return historia;
    }

    public void setHistoria(String historia) {
        this.historia = historia;
    }

    public abstract void exibirFicha();
}

