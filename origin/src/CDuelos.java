import java.util.HashMap;
import java.util.Map;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CDuelos {

    private Scanner teclado = new Scanner(System.in);
    private Jogador jogador1;
    private Jogador jogador2;
    private Map<Integer, Jogador> personagens = new HashMap<>();
    
    public void iniciarJogo() {
        int opc;
        do {
            exibirMenu();
            try {
                System.out.println("Escolha uma opção: ");
                opc = teclado.nextInt();

                switch (opc) {
                    case 1:
                        selecionarJogadores();

                        Partida partida = new Partida(jogador1, jogador2, teclado);
                        partida.iniciarJogo();
                        break;

                    case 2:
                        exibirDuelistas();
                        break;

                    case 3:
                        exibirRegras();
                        break;

                    case 0:
                        System.out.println("Encerrando o Circulo de Duelo...");
                        break;

                    default:
                        System.out.println("\nOpção invalida! Tente novamente.");
                }
            }catch(InputMismatchException e){
                System.out.println("\nEntrada inválida! Digite apenas números");
                teclado.nextLine();
                opc = -1;
            }

        } while(opc != 0);
    }

    private void exibirMenu(){
        System.out.println("\n========================================");
        System.out.println("           CIRCULO DE DUELOS");
        System.out.println("========================================");
        System.out.println("  1 - Iniciar duelo");
        System.out.println("  2 - Apresentar duelistas");
        System.out.println("  3 - Consultar regras");
        System.out.println("  0 - Sair");
        System.out.println("========================================");
    }

    private boolean selecaoValida(Jogador jogador1, Jogador jogador2) {

        if (jogador1.getClass() == jogador2.getClass()) {
            System.out.println("Os personagens devem ser diferentes!");
            return false;
        }

        if ((jogador1 instanceof BruxoDoBem && jogador2 instanceof BruxoDoBem) || (jogador1 instanceof BruxoDoMal && jogador2 instanceof BruxoDoMal)) {
            System.out.println("Os jogadores devem escolher lados opostos!");
            return false;
        }

        return true;
    }

    private void cadastrarPersonagem(){
        personagens.put(1, new HarryPotter());
        personagens.put(2, new Bellatrix());
        personagens.put(3, new LordVoldemort());
        personagens.put(4, new AlvoDumbledore());
    }

    private Jogador escolherPersonagem() {
        int opc;

        do {
            System.out.println("\nEscolha seu personagem:");
            System.out.println("1 - Harry Potter");
            System.out.println("2 - Bellatrix");
            System.out.println("3 - Lord Voldemort");
            System.out.println("4 - Alvo Dumbledore");

            opc = teclado.nextInt();

            if (!personagens.containsKey(opc)) {
                System.out.println("Personagem inválido!");
            }

        } while (!personagens.containsKey(opc));

        return personagens.get(opc);
    }


    private void selecionarJogadores() {
        cadastrarPersonagem();

        System.out.println("\nJOGADOR 1");
        jogador1 = escolherPersonagem();

        do {
            System.out.println("\nJOGADOR 2");
            jogador2 = escolherPersonagem();

        } while (!selecaoValida(jogador1, jogador2));

        System.out.println("\nJogadores selecionados com sucesso!");
        System.out.println("Jogador 1: " + jogador1.getNome());
        System.out.println("Jogador 2: " + jogador2.getNome());
    }

    private void exibirDuelistas(){
        cadastrarPersonagem();
        System.out.println("\n========== DUELISTAS ==========");

        for(Jogador personagem : personagens.values()) //valores de Map personagens..
        {
            personagem.apresentarPersonagem(); //polimorfismo da classe de tal personagem
            System.out.println("-------------------------------");
        }
    }

    private void exibirRegras(){
        System.out.println("\n========== REGRAS DO DUELO ==========");

        System.out.println("1 - O duelo acontece entre dois jogadores.");
        System.out.println("2 - Cada jogador inicia com 100 pontos de vida.");
        System.out.println("3 - Os personagens devem ser diferentes.");
        System.out.println("4 - Os personagens devem pertencer a lados opostos.");
        System.out.println("5 - Os jogadores alternam seus turnos.");
        System.out.println("6 - Os feiticos possuem quantidade limitada de usos.");
        System.out.println("7 - As pocoes possuem quantidade limitada de usos.");
        System.out.println("8 - Os ataques dependem da precisao.");
        System.out.println("9 - Cada personagem possui caracteristicas especiais.");
        System.out.println("10 - Vence o jogador que permanecer com vida.");

        System.out.println("=====================================");
    }
}
