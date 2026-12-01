package school.sptech;

public class Localidade {

    private Integer id;
    private String nome;
    private String descricao;
    private String regiao;

    public Localidade(Integer id, String nome, String descricao,
                      String regiao) {

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.regiao = regiao;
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

    public String getRegiao() {
        return regiao;
    }

    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }

    public void exibirDetalhes() {
        System.out.println("=== LOCALIDADE ===");
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Região: " + regiao);
    }
}

