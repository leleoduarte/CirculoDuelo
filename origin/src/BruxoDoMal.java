public abstract class BruxoDoMal extends Jogador {

    protected BruxoDoMal(String nome) {
        super(nome);

        getInventarioFeiticos().add(
                new Feitico("Crucio", 20, 3, true)
        );

        getInventarioFeiticos().add(
                new Feitico("Sectum sempra", 25, 2, false)
        );

        getInventarioFeiticos().add(
                new Feitico("Confringo", 10, -1, false)
        );

        getInventarioPocoes().add(
                new Pocao("Elixir de Horcrux", 15, 1)
        );

        getInventarioPocoes().add(
                new Pocao("Fortalecimento das Trevas", 0, 1)//mano tive a ideia de fazer essa poção de sorte q ou tira a chance do feitico adversario de acertar ou garante o proprio acerto
        );
    }
}
