package school.sptech;

public class Maia extends Personagem {

    private String ordem;

    public Maia(Integer id, String nome, String descricao,
                String origem, String historia, String ordem) {

        super(id, nome, descricao, origem, historia);
        this.ordem = ordem;
    }

    public String getOrdem() {
        return ordem;
    }

    public void setOrdem(String ordem) {
        this.ordem = ordem;
    }

    @Override
    public void exibirFicha() {
        System.out.println("=== FICHA DO MAIA ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Origem: " + getOrigem());
        System.out.println("História: " + getHistoria());
        System.out.println("Ordem: " + ordem);
    }
}

