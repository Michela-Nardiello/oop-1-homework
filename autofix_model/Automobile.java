package autofix_model;

public class Automobile extends Veicolo {

    private int numeroPorte;

    public Automobile(String targa, String marca, String modello, int kmAttuali, Cliente proprietario, int numeroPorte) {
        super(targa, marca, modello, kmAttuali, proprietario);
        this.numeroPorte = numeroPorte;
    }

    public int getNumeroPorte() {
        return numeroPorte;
    }

    public void setNumeroPorte(int numeroPorte) {
        this.numeroPorte = numeroPorte;
    }

    public String toString() {
        return super.toString() + ", Automobile{porte=" + numeroPorte + "}";
    }
}