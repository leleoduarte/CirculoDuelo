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
    public void iniciarJogo() {
        System.out.println("\n========== DUELO INICIADO ==========");

        while (!jogoAcabou()) {
            jogarTurno(jogadorAtual);

            if (!jogoAcabou()) {
                alternarTurno();
            }
        }
    }

    @Override
    public void jogarTurno(Jogador jogador) {
        Jogador adv = identificarAdversario(jogador);
        exibirStatus();

        System.out.println("\nVez de: " + jogador.getNome());
        System.out.println("Adversário: " + adv.getNome());
    }

    @Override
    public boolean jogoAcabou(){
        return !jogador1.estaVivo() || !jogador2.estaVivo();
    }

    private Jogador identificarAdversario(Jogador jogador) {
        if (jogador == jogador1) return jogador2;
        else return jogador1;
    }

    private void exibirStatus(){
        System.out.println("\n========== STATUS ==========");
        System.out.println(jogador1.getNome() + " | HP: " + jogador1.getVida());
        System.out.println(jogador2.getNome() + " | HP: " + jogador2.getVida());
        System.out.println("============================");
    }
}
