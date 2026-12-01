public class Bellatrix extends BruxoDoMal {

    public Bellatrix() {
        super("Bellatrix Lestrange");
    }

    @Override
    public void apresentarPersonagem() {
        System.out.println("Bellatrix Lestrange, a bruxa mais perigosa do mundo!");
    }

    public int poderBellatrix(int dano) {
        return dano + 3;
    }
}