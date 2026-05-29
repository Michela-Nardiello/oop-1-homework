package autofix_model;

import java.util.Objects;

public class PezzoRicambio {

    private String codicePezzo;
    private double prezzoUnitario;
    private int quantitaInMagazzino;

    public PezzoRicambio(String codicePezzo, double prezzoUnitario, int quantitaInMagazzino) {
        this.codicePezzo = codicePezzo;
        this.prezzoUnitario = prezzoUnitario;
        this.quantitaInMagazzino = quantitaInMagazzino;
    }

    public String getCodicePezzo() {
        return codicePezzo;
    }

    public void setCodicePezzo(String codicePezzo) {
        this.codicePezzo = codicePezzo;
    }

    public double getPrezzoUnitario() {
        return prezzoUnitario;
    }

    public void setPrezzoUnitario(double prezzoUnitario) {
        this.prezzoUnitario = prezzoUnitario;
    }

    public int getQuantitaInMagazzino() {
        return quantitaInMagazzino;
    }

    public void setQuantitaInMagazzino(int quantitaInMagazzino) {
        this.quantitaInMagazzino = quantitaInMagazzino;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        PezzoRicambio pezzo = (PezzoRicambio) o;
        return Objects.equals(codicePezzo, pezzo.codicePezzo);
    }

    public int hashCode() {
        return Objects.hash(codicePezzo);
    }

    public String toString() {
        return "PezzoRicambio{codice='" + codicePezzo + "', prezzo=" + prezzoUnitario + ", disponibili=" + quantitaInMagazzino + "}";
    }
}