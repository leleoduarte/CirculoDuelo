public class Bellatrix extends BruxoDoMal {

    public Bellatrix() {
        super("Bellatrix Lestrange");
    }

    @Override
    public void apresentarPersonagem() {
        System.out.println("Bellatrix Lestrange, a bruxa mais perigosa do mundo!");
    }

    @Override
    public int calcularDano(int dano) {
        return dano + 3;
    }
}