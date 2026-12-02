import java.util.ArrayList;
public abstract class Jogador {
    private String nome;
    private int vida;
    private boolean precisaoGarantida = false;

    private ArrayList<Feitico> feiticos;
    private ArrayList<Pocao> pocoes;//tem q criar essas duas classes ainda gg

    protected Jogador(String nome) {
        this.nome = nome;
        this.vida = 100;
        this.feiticos = new ArrayList<>();
        this.pocoes = new ArrayList<>();
    }

    public boolean isPrecisaoGarantida() { //DESCOBRI AGR QUE "is" É MAIS USADO PARA BOOLEAN, FIZ ALT + INSERT NO TECLADO, E ELE ME DEU ASSIM, MANEIRO!
        return precisaoGarantida;
    }

    public void setPrecisaoGarantida(boolean precisaoGarantida) {
        this.precisaoGarantida = precisaoGarantida;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }


    public boolean estaVivo() {
        return vida > 0;
    }

    public void receberDano(int dano) {
        if (dano >= 0) {
            vida = vida - dano;

            if (vida < 0) {
                vida = 0;
            }
        }
    }

    //recebe info de ql feitico foi usado, sobrecarga de metodos

    public void receberDano(Feitico feitico, int dano) {
        receberDano(dano);
    }

    public void recuperarVida(int quantidade) {
        if (quantidade >= 0) {
            vida = vida + quantidade;

            if (vida > 100) {
                vida = 100;
            }
        }
    }

    public abstract void apresentarPersonagem();


    protected ArrayList<Feitico> getInventarioFeiticos() {
        return feiticos;
    }

    protected ArrayList<Pocao> getInventarioPocoes() {
        return pocoes;
    }

    public int calcularDano(int dano){
        return dano;
    }

    public boolean possuiHabAtiva(){
        return false;
    }

    //comportamento padrão dos personagens
    public boolean habilidadeDisponivel(){
        return false;
    }
}



