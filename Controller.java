/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.e_19_06_2026;

/**
 *
 * @author HP
 */
public class Controller {
    private View v;
    private Archivio a;
    
    public Controller(){
        this.v = new View();
        this.a = new Archivio();
        this.a.caricaDatiPerTest();
    }
    
    public void avvia(){
        String valore;
        int sceltaMenu = 0;
        int numeroIscrizioni = 0;
        boolean flag, sw = true;
        
        do{
            flag = false;
            valore = this.v.menu();
            try{
                sceltaMenu = Integer.parseInt(valore);
                if((sceltaMenu < 1)|| (sceltaMenu > 5)){
                    flag = true;
                    this.v.stampaErrori("numero non valido, scegli tra 1 e 5: ");
                }
            }
            catch(NumberFormatException e){
                flag = true;
                this.v.stampaErrori("inserisci un numero, non altro:");
            }
            if(sceltaMenu == 1){
                flag = false;
                valore = this.v.restituisciValore("Inserisci il numero di iscrizioni: ");
                try{
                    numeroIscrizioni = Integer.parseInt(valore);
                    if(numeroIscrizioni <= 0){
                        flag = true;
                        this.v.stampaErrori("il numero non puo essere negativo");
                    }
                }
                catch(NumberFormatException e){
                    flag = true;
                    this.v.stampaErrori("non hai messo un numero. reinserisci: ");
                }
                if(!flag){ //aggiungo iscrizioni
                    for (int i = 0; i < numeroIscrizioni; i++){
                        int id;
                        String nome = "";
                        String cognome = "";
                        String corso = "";
                        String data = "";
                        int eta = 0;
                        String fascia = "";

                        //id = this.a.creaId();
                        do{
                            flag = false;
                            try {
                                nome = this.v.restituisciValore("Inserisci nome: ");
                                if(nome.isBlank()){
                                    throw new IllegalArgumentException("La stringa non puo essere vuota. Reinserisci: ");
                                }
                            } catch (IllegalArgumentException e){
                                flag = true;
                                this.v.stampaErrori("Errore: " + e.getMessage());
                            }
                        }while(flag);
                        do{
                            flag = false;
                            try {
                                cognome = this.v.restituisciValore("Inserisci cognome: ");
                                if(cognome.isBlank()){
                                    throw new IllegalArgumentException("La stringa non puo essere vuota. Reinserisci: ");
                                }
                            } catch (IllegalArgumentException e){
                                flag = true;
                                this.v.stampaErrori("Errore: " + e.getMessage());
                            }
                        }while(flag);
                        do{
                            flag = false;
                            try {
                                corso = this.v.restituisciValore("Inserisci corso: ");
                                if(corso.isBlank()){
                                    throw new IllegalArgumentException("La stringa non puo essere vuota. Reinserisci: ");
                                }
                            } catch (IllegalArgumentException e){
                                flag = true;
                                this.v.stampaErrori("Errore: " + e.getMessage());
                            }
                        }while(flag);
                        do{
                            flag = false;
                            try {
                                data = this.v.restituisciValore("Inserisci data: ");
                                if((data.length() != 10) || (data.indexOf('-') != 2) || (data.lastIndexOf('-') != 5)){
                                    flag = true;
                                    this.v.stampaErrori("scrivi la data in questo formato: dd-mm-aaaa");
                                }
                            }catch(IllegalArgumentException e) {
                                flag = true;
                                this.v.stampaErrori( "La stringa non può essere vuota. Reinserisci: ");
                            }
                        }while(flag);
                        do{
                            flag = false;
                            try {
                                valore = this.v.restituisciValore("Inserisci eta: ");
                                eta = Integer.parseInt(valore);
                                if (eta <= 0) {
                                    flag = true;
                                    this.v.stampaErrori( "L'eta deve essere maggiore di 0. Reinserisci: ");
                                }
                            } catch (NumberFormatException e) {
                                flag = true;
                                this.v.stampaErrori( "Devi inserire un numero. Reinserisci: ");
                            }
                        }while(flag);
                        this.a.aggiungiIscrizione(nome, cognome, corso, data, eta);
                    }
                }
            }
            else if(sceltaMenu == 2){
                if(this.a.getIscrizioni().length > 0){
                    this.a.ordinamento();
                    this.v.visualizzaIscrizioni(this.a);
                }
                else{
                    v.stampaErrori("non ci sono iscrizioni. niente da visualizzare\n\n");
                }
            }
            else if(sceltaMenu == 3){
                String corso = "";
                flag = false;
                int etaMinima = 0;
                
                if(this.a.getIscrizioni().length > 0){
                    do{
                        flag = false;
                        try{
                            corso = this.v.restituisciValore("Inserisci il nome del corso: ");
                            corso = corso.toLowerCase();
                        }
                        catch(IllegalArgumentException e){
                            flag = true;
                            this.v.stampaErrori("Il campo non puo essere vuoto; ");
                        }
                    }while(flag);
                    do{
                        flag = false;
                        try{
                            String app = this.v.restituisciValore("Inserisci l'eta minima: ");
                            etaMinima =Integer.parseInt(app);
                            if(etaMinima <= 0){
                                flag = true;
                                this.v.stampaErrori("eta non valida; ");
                            }
                        }
                        catch(NumberFormatException e){
                            flag = true;
                            this.v.stampaErrori("Devi scrivere un numero intero; ");
                        }
                    }while(flag);
                    Iscrizione[] parziale = this.a.trovaIscrizione(corso, etaMinima);
                    this.v.stampaArchivioParziale(parziale);
                }
               
            }
            else if(sceltaMenu == 4){
                String cognome = this.v.eliminaIscrizione("Inserisci il cognome da cercare: ");
                Iscrizione[] candidatiEliminazione = this.a.iscrizioniDaEliminare(cognome);
                if(candidatiEliminazione.length == 0){
                    this.v.stampaErrori("Non esistono iscrizioni con questo cognome.");
                }
                else{
                    this.v.stampaArchivioEliminazioni(candidatiEliminazione);
                }
                int indice = 0;
                do{
                    flag = false;
                    String valoreIndice = this.v.chiediIndice("Inserisci l'indice da eliminare: ");
                    try{
                        indice = Integer.parseInt(valoreIndice);
                    }
                    catch(NumberFormatException e){
                        flag = true;
                        this.v.stampaErrori("Inserire un numero");
                    }
                }while(flag);
                if(indice >= 1 && indice <= candidatiEliminazione.length){
                    int id = candidatiEliminazione[indice - 1].id();
                    this.a.eliminaIscrizione(id);
                    this.v.stampaArchivioParziale(a.getIscrizioni());
                }
                else{
                    this.v.stampaErrori("indice non valido");
                }
            }
            else if(sceltaMenu == 5){
                v.stampaErrori("ciao e saluti ai pupi");
                sw = false;
            }
            else{
                v.stampaErrori("scelta incomprensibile, reinserire");
            }
        }while(sw);
    }
}
