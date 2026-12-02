
public class AlvoDumbledore extends BruxoDoBem {

    private boolean habilidadeUtilizada;//mano pensei em dar umahabilidade especial pra eless tipo, dumbledore 1 vez por round recebe 50%do dano do ataque e devolve os outros 50%, mas  so 1 vex
    private boolean defesaAtivada = false;

    public AlvoDumbledore() {
        super("Alvo Dumbledore");
        this.habilidadeUtilizada = false;
    }

    @Override
    public void apresentarPersonagem() {
        System.out.println("Alvo Dumbledore, o bruxo mais poderoso do mundo!");
    }
    public int poderAlvo(int dano, boolean ativar) {//no circulo de duelos a]passa s ser true isso se o jogador quiser
        if (ativar && defesaAtivada && !habilidadeUtilizada) {
            habilidadeUtilizada = true;
            defesaAtivada = false;
            return (int) Math.round(dano * 0.5);
        }
        return dano;
    }

    @Override
    public boolean possuiHabAtiva(){
        return true;
    }

    //não é mais possivel ativar novamente uma habilidade já utilizada
    @Override
    public boolean habilidadeDisponivel(){
        return !habilidadeUtilizada && !defesaAtivada;
    }

    public boolean ativarDefesa(){
        if(habilidadeUtilizada || defesaAtivada){
            return false;
        }
        defesaAtivada = true;
        return true;
    }

    public boolean isDefesaAtivada() {
        return defesaAtivada;
    }
}
