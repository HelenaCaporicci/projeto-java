package school.sptech;

public class Batalha extends Evento {

    private String resultado;
    private String exercitosEnvolvidos;

    public Batalha(Integer id, String nome, String descricao,
                   Integer ordemCronologica, Integer idFilme,
                   Integer idLocalidade, String resultado,
                   String exercitosEnvolvidos) {

        super(id, nome, descricao, ordemCronologica,
                idFilme, idLocalidade);

        this.resultado = resultado;
        this.exercitosEnvolvidos = exercitosEnvolvidos;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getExercitosEnvolvidos() {
        return exercitosEnvolvidos;
    }

    public void setExercitosEnvolvidos(String exercitosEnvolvidos) {
        this.exercitosEnvolvidos = exercitosEnvolvidos;
    }

    public void exibirResultado() {
        System.out.println("=== BATALHA ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Resultado: " + resultado);
        System.out.println("Exércitos envolvidos: " + exercitosEnvolvidos);
    }
}

