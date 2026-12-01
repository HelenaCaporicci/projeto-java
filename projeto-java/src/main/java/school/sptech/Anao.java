package school.sptech;

public class Anao extends Personagem {

    private String especialidade;

    public Anao(Integer id, String nome, String descricao,
                String origem, String historia, String especialidade) {

        super(id, nome, descricao, origem, historia);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public void exibirFicha() {
        System.out.println("=== FICHA DO ANÃO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Origem: " + getOrigem());
        System.out.println("História: " + getHistoria());
        System.out.println("Especialidade: " + especialidade);
    }
}

