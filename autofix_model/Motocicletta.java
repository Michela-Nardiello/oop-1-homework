package autofix_model;

public class Motocicletta extends Veicolo {

    private int cilindrata;

    public Motocicletta(String targa, String marca, String modello, int kmAttuali, Cliente proprietario, int cilindrata) {
        super(targa, marca, modello, kmAttuali, proprietario);
        this.cilindrata = cilindrata;
    }

    public int getCilindrata() {
        return cilindrata;
    }

    public void setCilindrata(int cilindrata) {
        this.cilindrata = cilindrata;
    }

    public String toString() {
        return super.toString() + ", Motocicletta{cilindrata=" + cilindrata + " cc}";
    }
}