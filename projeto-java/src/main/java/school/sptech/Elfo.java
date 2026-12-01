package school.sptech;

public class Elfo extends Personagem {

    private String habilidade;

    public Elfo(Integer id, String nome, String descricao,
                String origem, String historia, String habilidade) {

        super(id, nome, descricao, origem, historia);
        this.habilidade = habilidade;
    }

    public String getHabilidade() {
        return habilidade;
    }

    public void setHabilidade(String habilidade) {
        this.habilidade = habilidade;
    }

    @Override
    public void exibirFicha() {
        System.out.println("=== FICHA DO ELFO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Origem: " + getOrigem());
        System.out.println("História: " + getHistoria());
        System.out.println("Habilidade: " + habilidade);
    }
}

