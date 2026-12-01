package school.sptech;

public class Artefato {

    private Integer id;
    private String nome;
    private String descricao;
    private String poder;

    public Artefato(Integer id, String nome, String descricao,
                    String poder) {

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.poder = poder;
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

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public void exibirDetalhes() {
        System.out.println("=== ARTEFATO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Poder: " + poder);
    }
}

