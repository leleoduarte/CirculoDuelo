public class LordVoldemort extends BruxoDoMal {

    private boolean habilidadeUtilizada;
    public LordVoldemort() {
        super("Lord Voldemort");
        this.habilidadeUtilizada = false;
    }
    @Override
    public void apresentarPersonagem() {
        System.out.println("Lord Voldemort, aquele cujo nome não deve ser pronunciado!");
    }

    public boolean avadaKedavra(boolean ativar, Jogador adversario) {
        if (!ativar || habilidadeUtilizada || adversario.getVida() > 15) {
            return false;
        }
        habilidadeUtilizada = true;
        int numeroAleatorio = Jogo.criarNumeroAleatorio();
        if (numeroAleatorio >= 21) {
            adversario.receberDano(adversario.getVida());
            return true;
        }
        return false;
    }

    @Override
    public boolean possuiHabAtiva(){
        return true;
    }

    @Override
    public boolean habilidadeDisponivel(){
        return !habilidadeUtilizada;
    }

    //validando a habilidade na propria classe
    public boolean podeUtilizarHabilidade(Jogador adversario) {
        return habilidadeDisponivel() && adversario.getVida() <= 15;
    }


}