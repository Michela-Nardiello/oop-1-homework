package autofix_controller;

import autofix_model.*;

import java.util.ArrayList;
import java.util.Date;

public class Controller {

    private ArrayList<Cliente> clienti;
    private ArrayList<Veicolo> veicoli;
    private ArrayList<Intervento> interventi;
    private ArrayList<PezzoRicambio> magazzino;

    public Controller() {
        clienti = new ArrayList<>();
        veicoli = new ArrayList<>();
        interventi = new ArrayList<>();
        magazzino = new ArrayList<>();
    }

    public void aggiungiCliente(String nome, String telefono) {
        Cliente cliente = new Cliente(nome, telefono);
        clienti.add(cliente);
    }

    public void aggiungiAutomobile(String targa, String marca, String modello, int kmAttuali, Cliente proprietario, int numeroPorte) {
        Automobile automobile = new Automobile(targa, marca, modello, kmAttuali, proprietario, numeroPorte);
        veicoli.add(automobile);
    }

    public void aggiungiMotocicletta(String targa, String marca, String modello, int kmAttuali, Cliente proprietario, int cilindrata) {
        Motocicletta motocicletta = new Motocicletta(targa, marca, modello, kmAttuali, proprietario, cilindrata);
        veicoli.add(motocicletta);
    }

    public void aggiungiPezzoRicambio(String codicePezzo, double prezzoUnitario, int quantitaInMagazzino) {
        PezzoRicambio pezzo = new PezzoRicambio(codicePezzo, prezzoUnitario, quantitaInMagazzino);
        magazzino.add(pezzo);
    }

    public void creaIntervento(Date dataInizio, String descrizioneGuasto, double costoManodopera, Veicolo veicoloAssociato) {
        Intervento intervento = new Intervento(dataInizio, descrizioneGuasto, costoManodopera, veicoloAssociato);
        interventi.add(intervento);
    }

    public ArrayList<Cliente> getClienti() {
        return clienti;
    }

    public ArrayList<Veicolo> getVeicoli() {
        return veicoli;
    }

    public ArrayList<Intervento> getInterventi() {
        return interventi;
    }

    public ArrayList<PezzoRicambio> getMagazzino() {
        return magazzino;
    }
}