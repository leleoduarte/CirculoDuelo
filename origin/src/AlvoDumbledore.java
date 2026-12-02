
public class AlvoDumbledore extends BruxoDoBem {

    private boolean habilidadeUtilizada;//mano pensei em dar umahabilidade especial pra eless tipo, dumbledore 1 vez por round recebe 50%do dano do ataque e devolve os outros 50%, mas  so 1 vex

    public AlvoDumbledore() {
        super("Alvo Dumbledore");
        this.habilidadeUtilizada = false;
    }

    @Override
    public void apresentarPersonagem() {
        System.out.println("Alvo Dumbledore, o bruxo mais poderoso do mundo!");
    }
    public int poderAlvo(int dano, boolean ativar) {//no circulo de duelos a]passa s ser true isso se o jogador quiser
        if (ativar && !habilidadeUtilizada) {
            habilidadeUtilizada = true;
            return (int) Math.round(dano * 0.5);
        }

        return dano;
    }

    @Override
    public boolean possuiHabAtiva(){
        return true;
    }

    @Override
    public boolean habilidadeDisponivel(){
        return !habilidadeUtilizada;
    }
}
