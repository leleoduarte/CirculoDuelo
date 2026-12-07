import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Musica musica = new Musica();
        musica.tocar();

        CDuelos jogo =  new CDuelos();

        jogo.iniciarJogo();

        musica.parar();
    }
}