import java.util.Scanner;

public class Partida implements Jogo {
    private Jogador jogador1;
    private Jogador jogador2;
    private Jogador jogadorAtual;
    private Scanner teclado;

    public Partida(Jogador jogador1, Jogador jogador2, Scanner teclado) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.teclado = teclado;
        this.jogadorAtual = jogador1;
    }

    @Override
    public void iniciarJogo() {}

    @Override
    public void jogarTurno(Jogador jogador) {}

    @Override
    public boolean jogoAcabou(){return false;}


}
