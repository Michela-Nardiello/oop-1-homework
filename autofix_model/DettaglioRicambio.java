package autofix_model;

public class DettaglioRicambio {

    private PezzoRicambio pezzo;
    private int quantitaUsata;
    private double prezzoEffettivo;

    public DettaglioRicambio(PezzoRicambio pezzo, int quantitaUsata, double prezzoEffettivo) {
        this.pezzo = pezzo;
        this.quantitaUsata = quantitaUsata;
        this.prezzoEffettivo = prezzoEffettivo;
    }

    public PezzoRicambio getPezzo() {
        return pezzo;
    }

    public void setPezzo(PezzoRicambio pezzo) {
        this.pezzo = pezzo;
    }

    public int getQuantitaUsata() {
        return quantitaUsata;
    }

    public void setQuantitaUsata(int quantitaUsata) {
        this.quantitaUsata = quantitaUsata;
    }

    public double getPrezzoEffettivo() {
        return prezzoEffettivo;
    }

    public void setPrezzoEffettivo(double prezzoEffettivo) {
        this.prezzoEffettivo = prezzoEffettivo;
    }

    public String toString() {
        return "DettaglioRicambio{pezzo=" + pezzo.getCodicePezzo() + ", quantita=" + quantitaUsata + ", prezzo=" + prezzoEffettivo + "}";
    }
}