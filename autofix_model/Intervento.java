package autofix_model;

import java.util.ArrayList;
import java.util.Date;

public class Intervento {

    private Date dataInizio;
    private String descrizioneGuasto;
    private double costoManodopera;
    private StatoIntervento stato;
    private Veicolo veicoloAssociato;
    private ArrayList<DettaglioRicambio> ricambiUtilizzati;

    public Intervento(Date dataInizio, String descrizioneGuasto, double costoManodopera, Veicolo veicoloAssociato) {
        this.dataInizio = dataInizio;
        this.descrizioneGuasto = descrizioneGuasto;
        this.costoManodopera = costoManodopera;
        this.stato = StatoIntervento.IN_ATTESA;
        this.veicoloAssociato = veicoloAssociato;
        this.ricambiUtilizzati = new ArrayList<>();
    }

    public void aggiungiRicambio(PezzoRicambio pezzo, int quantita) throws Exception {
        if (quantita <= 0) {
            throw new Exception("La quantità deve essere maggiore di zero");
        }

        if (quantita > pezzo.getQuantitaInMagazzino()) {
            throw new Exception("Scorte insufficienti per il pezzo: " + pezzo.getCodicePezzo());
        }

        pezzo.setQuantitaInMagazzino(pezzo.getQuantitaInMagazzino() - quantita);

        DettaglioRicambio dettaglio = new DettaglioRicambio(pezzo, quantita, pezzo.getPrezzoUnitario());
        ricambiUtilizzati.add(dettaglio);
    }

    public Date getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(Date dataInizio) {
        this.dataInizio = dataInizio;
    }

    public String getDescrizioneGuasto() {
        return descrizioneGuasto;
    }

    public void setDescrizioneGuasto(String descrizioneGuasto) {
        this.descrizioneGuasto = descrizioneGuasto;
    }

    public double getCostoManodopera() {
        return costoManodopera;
    }

    public void setCostoManodopera(double costoManodopera) {
        this.costoManodopera = costoManodopera;
    }

    public StatoIntervento getStato() {
        return stato;
    }

    public void setStato(StatoIntervento stato) {
        this.stato = stato;
    }

    public Veicolo getVeicoloAssociato() {
        return veicoloAssociato;
    }

    public void setVeicoloAssociato(Veicolo veicoloAssociato) {
        this.veicoloAssociato = veicoloAssociato;
    }

    public ArrayList<DettaglioRicambio> getRicambiUtilizzati() {
        return ricambiUtilizzati;
    }

    public String toString() {
        return "Intervento{veicolo=" + veicoloAssociato.getTarga() + ", stato=" + stato + ", guasto='" + descrizioneGuasto + "'}";
    }
}