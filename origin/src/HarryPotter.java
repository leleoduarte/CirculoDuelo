public class HarryPotter extends BruxoDoBem {

    public HarryPotter() {
        super("Harry Potter");
    }

    @Override
    public void apresentarPersonagem() {
        System.out.println("Harry Potter, o menino que sobreviveu!");
    }
    @Override
    public void receberDano(Feitico feitico, int dano) {
        if (feitico.isMaldicao()) {
            dano = (int) Math.round(dano * 0.75);
        }

        super.receberDano(dano);
    }
}