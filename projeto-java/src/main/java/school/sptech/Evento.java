package school.sptech;

public class Evento {

    private Integer id;
    private String nome;
    private String descricao;
    private Integer ordemCronologica;
    private Integer idFilme;
    private Integer idLocalidade;

    public Evento(Integer id, String nome, String descricao,
                  Integer ordemCronologica, Integer idFilme,
                  Integer idLocalidade) {

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.ordemCronologica = ordemCronologica;
        this.idFilme = idFilme;
        this.idLocalidade = idLocalidade;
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

    public Integer getOrdemCronologica() {
        return ordemCronologica;
    }

    public void setOrdemCronologica(Integer ordemCronologica) {
        this.ordemCronologica = ordemCronologica;
    }

    public Integer getIdFilme() {
        return idFilme;
    }

    public void setIdFilme(Integer idFilme) {
        this.idFilme = idFilme;
    }

    public Integer getIdLocalidade() {
        return idLocalidade;
    }

    public void setIdLocalidade(Integer idLocalidade) {
        this.idLocalidade = idLocalidade;
    }

    public void exibirDetalhes() {
        System.out.println("=== EVENTO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Ordem cronológica: " + ordemCronologica);
        System.out.println("ID do filme: " + idFilme);
        System.out.println("ID da localidade: " + idLocalidade);
    }
}

