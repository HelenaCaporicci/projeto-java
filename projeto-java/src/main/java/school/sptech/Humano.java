package school.sptech;

public class Humano extends Personagem {

    private String reino;

    public Humano(Integer id, String nome, String descricao,
                  String origem, String historia, String reino) {

        super(id, nome, descricao, origem, historia);
        this.reino = reino;
    }

    public String getReino() {
        return reino;
    }

    public void setReino(String reino) {
        this.reino = reino;
    }

    @Override
    public void exibirFicha() {
        System.out.println("=== FICHA DO HUMANO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Origem: " + getOrigem());
        System.out.println("História: " + getHistoria());
        System.out.println("Reino: " + reino);
    }
}

