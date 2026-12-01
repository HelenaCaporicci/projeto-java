package school.sptech;

public class Hobbit extends Personagem {

    private String caracteristica;

    public Hobbit(Integer id, String nome, String descricao,
                  String origem, String historia, String caracteristica) {

        super(id, nome, descricao, origem, historia);
        this.caracteristica = caracteristica;
    }

    public String getCaracteristica() {
        return caracteristica;
    }

    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }

    @Override
    public void exibirFicha() {
        System.out.println("=== FICHA DO HOBBIT ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Origem: " + getOrigem());
        System.out.println("História: " + getHistoria());
        System.out.println("Característica: " + caracteristica);
    }
}

