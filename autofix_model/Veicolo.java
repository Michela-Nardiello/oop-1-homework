package autofix_model;

import java.util.Objects;

public class Veicolo {

    private String targa;
    private String marca;
    private String modello;
    private int kmAttuali;
    private Cliente proprietario;

    public Veicolo(String targa, String marca, String modello, int kmAttuali, Cliente proprietario) {
        this.targa = targa;
        this.marca = marca;
        this.modello = modello;
        this.kmAttuali = kmAttuali;
        this.proprietario = proprietario;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public int getKmAttuali() {
        return kmAttuali;
    }

    public void setKmAttuali(int kmAttuali) {
        this.kmAttuali = kmAttuali;
    }

    public Cliente getProprietario() {
        return proprietario;
    }

    public void setProprietario(Cliente proprietario) {
        this.proprietario = proprietario;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Veicolo veicolo = (Veicolo) o;
        return Objects.equals(targa, veicolo.targa);
    }

    public int hashCode() {
        return Objects.hash(targa);
    }

    public String toString() {
        return "Veicolo{targa='" + targa + "', marca='" + marca + "', modello='" + modello + "', km=" + kmAttuali + "}";
    }
}