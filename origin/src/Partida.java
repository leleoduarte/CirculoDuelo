import java.util.InputMismatchException;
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
        exibirResultado();
    }

    @Override
    public void jogarTurno(Jogador jogador) {
        Jogador adv = identificarAdversario(jogador);
        boolean jogou = false;
        exibirStatus();

        System.out.println("\nVez de: " + jogador.getNome());
        do{
            exibirMenuTurno(jogador);
            try{
                int opc = teclado.nextInt();

                switch(opc){
                    case 1:
                        Feitico feitico = escolherFeitico(jogador);

                        if(feitico != null){
                            System.out.println("Feitiço escolhido: " + feitico.getNome());
                            utilizarFeitico(jogador, feitico, adv);
                            jogou = true;
                        }
                        break;
                    case 2:
                        Pocao pocao = escolherPocao(jogador);
                        if(pocao != null){
                            utilizarPocao(jogador, pocao);
                            jogou = true;
                        }
                        break;
                    case 3:
                        jogou = utilizarHabilidadeEspecial(jogador, adv);
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números!");
                teclado.nextLine();
            }
        }while(!jogou);

        System.out.println("Adversário: " + adv.getNome());
    }

    @Override
    public boolean jogoAcabou(){
        return !jogador1.estaVivo() || !jogador2.estaVivo();
    }

    private void alternarTurno(){
        if(jogadorAtual == jogador1){
            jogadorAtual = jogador2;
        }
        else jogadorAtual = jogador1;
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

    private void exibirMenuTurno(Jogador jogador) {
        System.out.println("\n========== AÇÕES ==========");
        System.out.println("1 - Utilizar feitiço");
        System.out.println("2 - Utilizar poção");
        if(jogador.possuiHabAtiva()){
            if(jogador.habilidadeDisponivel()){
            System.out.println("3 - Utilizar habilidade especial");
            }
            else {
                System.out.println("3 - Habilidade especial indisponível");
            }
        }
        System.out.println("===========================");
        System.out.print("Escolha uma ação: ");
    }

    private void exibirFeitico(Jogador jogador) {
        String usos;
        System.out.println("\n========== FEITIÇOS ==========");
        for(int i = 0; i < jogador.getInventarioFeiticos().size(); i++){
            Feitico feitico = jogador.getInventarioFeiticos().get(i);
            if(feitico.getQuantidadeUsos() == -1){
                usos = "Ilimitado";
            }
            else usos = String.valueOf(feitico.getQuantidadeUsos());
            System.out.println((i + 1) + " - " + feitico.getNome() + " | Dano: " + feitico.getDano() + " | Usos: " + usos);
        }
        System.out.println("0 - Voltar");
    }

    private Feitico escolherFeitico(Jogador jogador) {
        do{
            exibirFeitico(jogador);
            System.out.println("Escolha um feitiço: ");
            int opc =  teclado.nextInt();

            if(opc == 0) return null;

            if(opc < 1 || opc > jogador.getInventarioFeiticos().size())
            {
                System.out.println("Opção inválida!");
            }
            else {
                Feitico feitico = jogador.getInventarioFeiticos().get(opc - 1); //a lista ta startando no 1
                if(feitico.temUsosDisponiveis()){
                    return feitico;
                }
                else{
                    System.out.println("Este feitiço não possui mais usos!");
                }
            }
        }while(true);
    }

    private void utilizarFeitico(Jogador jogador, Feitico feitico, Jogador adversario) {
        feitico.consumirUso();

        System.out.println(jogador.getNome() + " utilizou " +  feitico.getNome());
        if(verificarPrecisao(jogador)){
            //agora o proprio objeto determinara o valor do dano, se for a bellatrix, fica normal
            int dano = jogador.calcularDano(feitico.getDano());
            if(adversario instanceof AlvoDumbledore){
                AlvoDumbledore alvo = (AlvoDumbledore)adversario;
                if(alvo.isDefesaAtivada()){
                    dano = alvo.poderAlvo(dano, true);
                    System.out.println("Defesa de Alvo Dumbledore aplicada!"); //defesa sera aplicada na proxima interação bem sucedida.
                }
            }

            adversario.receberDano(feitico, dano); //recebendo dano por meio de feitiço
            System.out.println("O feitiço acertou!");
        }
        else System.out.println("O feitiço errou!");
        if(feitico.getQuantidadeUsos() == -1){
            System.out.println("Usos restantes: Ilimitado");
        }
        else System.out.println("Usos restantes: " + feitico.getQuantidadeUsos());
    }

    private boolean verificarPrecisao(Jogador jogador){
        if(jogador.isPrecisaoGarantida()){
            jogador.setPrecisaoGarantida(false);
            return true;
        }
        int precisao = Jogo.criarNumeroAleatorio();
        return precisao >= 21; //apenas para saber se acertou ou não
    }

    private void exibirPocoes(Jogador jogador) {
        System.out.println("\n========== POÇÕES ==========");

        for(int i = 0; i < jogador.getInventarioPocoes().size(); i++){
            Pocao pocao = jogador.getInventarioPocoes().get(i);

            System.out.println((i + 1) + " - " + pocao.getNome() + " | Recuperação: " + pocao.getRecuperacao() + " | Usos: " + pocao.getQuantidadeUsos());
        }
        System.out.println("0 - Voltar");
    }

    private Pocao escolherPocao(Jogador jogador) {
        do {
            exibirPocoes(jogador);
            System.out.println("Escolha um pocao: ");
            int opc = teclado.nextInt();
            if (opc == 0) return null;

            if (opc < 1 || opc > jogador.getInventarioPocoes().size()) System.out.println("Opção inválida!");

            else{
                Pocao pocao = jogador.getInventarioPocoes().get(opc - 1);
                if (pocao.temUsosDisponiveis()) {
                    return pocao;
                } else {
                    System.out.println("Esta poção não possui mais usos!");
                }
            }
        }while (true);
    }

    private void utilizarPocao(Jogador jogador, Pocao pocao) {
        pocao.consumirUso();
        System.out.println(jogador.getNome() + " utilizou " + pocao.getNome());

        if (pocao.getRecuperacao() > 0) {
            int vidaA = jogador.getVida();
            jogador.recuperarVida(pocao.getRecuperacao());
            int vidaRec = jogador.getVida() - vidaA;

            System.out.println("Vida recuperada: " + vidaRec);
        }
        else {
            jogador.setPrecisaoGarantida(true);
            System.out.println("O próximo feitiço terá precisão garantida!");
        }
        System.out.println("Usos restantes: " + pocao.getQuantidadeUsos());
    }

    private boolean utilizarHabilidadeEspecial(Jogador jogador, Jogador adversario) {
        if (!jogador.possuiHabAtiva()) {
            System.out.println("Este jogador não possui habilidade ativa!");
            return false;
        }
        if (!jogador.habilidadeDisponivel()) {
            System.out.println("Habilidade já utilizada!");
            return false;
        }

        if (jogador instanceof AlvoDumbledore) {
            AlvoDumbledore alvo = (AlvoDumbledore) jogador;

            if (alvo.ativarDefesa()) {
                System.out.println("Defesa especial ativada");
                return true;
            }
        }

        if(jogador instanceof LordVoldemort){
            LordVoldemort lord = (LordVoldemort) jogador;
            if(!lord.podeUtilizarHabilidade(adversario)){
                System.out.println("Não é possivel utilizar habilidade!");
                return false;
            }
            boolean sucesso = lord.avadaKedavra(true,adversario);

            if(sucesso) System.out.println("Habilidade especial bem-sucedida!");
            else System.out.println("A habilidade especial falhou!");
            return true; //sera true de qualquer jeito, pois ja usou a habilidade
        }
        return false;
    }

    private void exibirResultado(){
        System.out.println("\n========== FIM DO DUELO ==========");
        if(jogador1.estaVivo() && !jogador2.estaVivo()) System.out.println("Vencedor: " + jogador1.getNome());
        else if(!jogador1.estaVivo() && jogador2.estaVivo()) System.out.println("Vencedor: " + jogador2.getNome());
        else System.out.println("O duelo terminou empatado!");

        exibirStatus();
        System.out.println("=================================");
    }

}
