package school.sptech;

public class Filme {

    private Integer id;
    private String titulo;
    private Integer anoLancamento;
    private String sinopse;
    private Integer ordemNarrativa;
    private Integer idTrilogia;

    public Filme(Integer id, String titulo, Integer anoLancamento,
                 String sinopse, Integer ordemNarrativa, Integer idTrilogia) {

        this.id = id;
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
        this.sinopse = sinopse;
        this.ordemNarrativa = ordemNarrativa;
        this.idTrilogia = idTrilogia;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public Integer getOrdemNarrativa() {
        return ordemNarrativa;
    }

    public void setOrdemNarrativa(Integer ordemNarrativa) {
        this.ordemNarrativa = ordemNarrativa;
    }

    public Integer getIdTrilogia() {
        return idTrilogia;
    }

    public void setIdTrilogia(Integer idTrilogia) {
        this.idTrilogia = idTrilogia;
    }

    public void exibirDetalhes() {
        System.out.println("=== FILME ===");
        System.out.println("Título: " + titulo);
        System.out.println("Ano de lançamento: " + anoLancamento);
        System.out.println("Sinopse: " + sinopse);
        System.out.println("Ordem narrativa: " + ordemNarrativa);
    }
}

