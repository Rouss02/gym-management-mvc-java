/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.e_19_06_2026;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

/**
 *
 * @author HP
 */
public class Archivio {
    private Iscrizione[] iscrizioni;
    private int dim;
    private Collection<Integer> idUsati;
    
    public Archivio(){
        this.iscrizioni = new Iscrizione[0];
        this.dim = 0;
        this.idUsati = new HashSet();
    }
    
    private int creaId(){
        int id;
        
        do{
            id = (int)(Math.random() * 2000) + 1;
        }while(this.idUsati.contains(id));
        this.idUsati.add(id);
        
        return id;
    }
    
    public void aggiungiIscrizione(String nome, String cognome, String corso,
                                    String data, int eta){
        int id = creaId();
        String fascia;
        
        if(eta < 18){
            fascia = "junior";
        }
        else if(eta >= 18 && eta <= 60){
            fascia = "adulto";
        }
        else{
            fascia = "senior";
        }
        //da qua diventa immutabile
        Iscrizione i = new Iscrizione(id, nome, cognome, corso, data, eta, fascia);
        iscrizioni = Arrays.copyOf(iscrizioni, dim + 1);
        iscrizioni[dim] = i; 
        dim++;
    }
    
    public void ordinamento(){
        Arrays.sort(this.iscrizioni);
    }
    
    public Iscrizione[] getIscrizioni(){
        return this.iscrizioni;
    }
    
    public Iscrizione[] trovaIscrizione(String corso, int etaMinima){
        Iscrizione[] parziale = new Iscrizione[0]; //dimensione vuota
        int indice = 0;
        String c;
        
        for(Iscrizione x : this.iscrizioni){
            c = x.corso().toLowerCase();
            if(c.contains(corso) && x.eta() >= etaMinima){
                parziale = Arrays.copyOf(parziale, indice + 1);
                parziale[indice] = x;
                indice++;
            }
        }
        
        return parziale;
    }
    
    public Iscrizione[] iscrizioniDaEliminare(String cognome){
        Iscrizione[] candidatiEliminazione = new Iscrizione[0];
        int indice = 0;
        
        for(Iscrizione x : this.iscrizioni){
            if(x.cognome().equalsIgnoreCase(cognome)){
                candidatiEliminazione = Arrays.copyOf(candidatiEliminazione, indice + 1);
                candidatiEliminazione[indice] = x; 
                indice++;
            }
        }
        
        return candidatiEliminazione;
    }
    
    public void eliminaIscrizione(int id){
        int indice = 0;
        
        for(int i = 0; i < dim; i++){
            if(this.iscrizioni[i].id() == id){
                indice = i;
            }
        }
        
        for(int i = indice; i < dim - 1; i++){
            this.iscrizioni[i] = this.iscrizioni[i + 1];
        }
        
        Arrays.copyOf(iscrizioni, dim - 1);
        this.dim--;
        
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("----------------------------------------------------------------------------\n");
        sb.append(String.format("%4s %-15s %-15s %-20s %-12s %3s %-15s%n", 
                    "ID",
                    "NOME",
                    "COGNOME",
                    "CORSO",
                    "DATA",
                    "ETA",
                    "FASCIA"
        ));
        sb.append("----------------------------------------------------------------------------\n");
        for(Iscrizione x : this.iscrizioni){
            sb.append(x);
        }
        return sb.toString();
    }
    
    public void caricaDatiPerTest(){
        aggiungiIscrizione("Mario", "Rossi",  "Java Base", "12-03-2025", 24);
        aggiungiIscrizione("Giulia", "Bianchi",  "Python Avanzato", "18-03-2025", 28);
        aggiungiIscrizione("Luca", "Rossi",  "Cloud", "20-03-2025", 35);
        aggiungiIscrizione("Sara", "Verdi", "Java Base", "25-03-2025", 22);
        aggiungiIscrizione("Alessandro", "Neri", "Cybersecurity", "28-03-2025", 41);
        aggiungiIscrizione("Francesca", "Rossi", "HTML", "02-04-2025", 19);
        aggiungiIscrizione("Davide", "Gialli",  "Java Base", "05-04-2025", 30);
        aggiungiIscrizione("Chiara", "Bianchi", "Robotica", "10-04-2025", 26);
        aggiungiIscrizione("Matteo", "Neri", "Python Avanzato", "12-04-2025", 32);
        aggiungiIscrizione("Valentina", "Rossi", "Linux", "15-04-2025", 45);
        aggiungiIscrizione("Andrea", "Verdi", "C++ Base", "18-04-2025", 21);
        aggiungiIscrizione("Elisa", "Gialli", "PHP", "20-04-2025", 29);
        aggiungiIscrizione("Simone", "Rossi", "Matematica","22-04-2025", 38);
        aggiungiIscrizione("Martina", "Bianchi", "Java Base", "25-04-2025", 23);
        aggiungiIscrizione("Federico", "Neri", "Gaming Dev", "30-04-2025", 27);
        aggiungiIscrizione("Ilaria", "Rossi", "Cloud", "10-05-2025", 34);
        aggiungiIscrizione("Gabriele", "Bianchi", "Java Base", "15-05-2025", 31);
        aggiungiIscrizione("Aurora", "Rossi", "AI Base", "20-05-2025", 20);
        aggiungiIscrizione("Riccardo", "Verdi", "Python Avanzato", "25-05-2025", 40);
        aggiungiIscrizione("Beatrice", "Gialli", "HTML", "30-05-2025", 25);	
    }
}
