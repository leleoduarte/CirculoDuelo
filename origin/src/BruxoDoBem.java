public abstract class BruxoDoBem extends Jogador{

    protected BruxoDoBem(String nome) {
        super(nome);

        getInventarioFeiticos().add(
                new Feitico("Expelliarmus", 15, 3, false)
        );

        getInventarioFeiticos().add(
                new Feitico("Estupefaça", 20, 3, false)
        );

        getInventarioFeiticos().add(
                new Feitico("Expecto Patrono", 10, -1, false)
        );

        getInventarioPocoes().add(
                new Pocao("Poção Wiggenweld", 20, 2)
        );

        getInventarioPocoes().add(
                new Pocao("Poção Felix Felicis", 0, 1)//mano tive a ideia de fazer essa poção de sorte q ou tira a chance do feitico adversario de acertar ou garante o proprio acerto
        );

    }
}
