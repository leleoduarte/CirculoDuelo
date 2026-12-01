import java.util.HashMap;
import java.util.Map;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CDuelos {

    private Scanner teclado = new Scanner(System.in);
    private boolean jogadoresSelecionados;
    private Jogador jogador1;
    private Jogador jogador2;
    private Map<Integer, Jogador> personagens = new HashMap<>();
    
    public void iniciarJogo(){
        int opc;
        do {
            exibirMenu();
            try {
                System.out.println("Escolha uma opção: ");
                opc = teclado.nextInt();

                switch (opc) {
                    case 1:

                        if(jogadoresSelecionados == true){
                            System.out.println("Iniciando duelo...");

                        }
                        else{
                            System.out.println("\nOs dois jogadores precisam ser selecionados primeiro!");
                            System.out.println("Prepare os participantes antes de iniciar.");
                        }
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
        jogadoresSelecionados = false;
        cadastrarPersonagem();

        System.out.println("\nJOGADOR 1");
        jogador1 = escolherPersonagem();

        do {
            System.out.println("\nJOGADOR 2");
            jogador2 = escolherPersonagem();

        } while (!selecaoValida(jogador1, jogador2));

        jogadoresSelecionados = true;

        System.out.println("\nJogadores selecionados com sucesso!");
        System.out.println("Jogador 1: " + jogador1.getNome());
        System.out.println("Jogador 2: " + jogador2.getNome());
    }

    private void exibirDuelistas(){
        System.out.println("\nAqui serão apresentados os personagens de duelo...");
    }

    private void exibirRegras(){
        System.out.println("\nLista de regras...");
    }
}
