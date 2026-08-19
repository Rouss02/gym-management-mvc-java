/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.e_19_06_2026;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class View {
    static Scanner input = new Scanner(System.in);
    
    public String restituisciValore(String s){
        String valore;
        
        System.out.print(s);
        valore = input.nextLine();
        
        return valore;
    }
    
    public void visualizzaIscrizioni(Archivio a){
        System.out.println(a);
    }
    
    public void stampaErrori(String s){
        System.out.println("\n" + s + "\n");
    }
    
    public void stampaArchivioParziale(Iscrizione[] parziale){
        System.out.println("----------------------------------------------------------------------------\n");
        System.out.printf("%4s %-15s %-15s %-20s %-12s %3s %-15s%n", 
                    "ID",
                    "NOME",
                    "COGNOME",
                    "CORSO",
                    "DATA",
                    "ETA",
                    "FASCIA"
        );
        System.out.println("----------------------------------------------------------------------------\n");
        for(Iscrizione x : parziale){
            System.out.print(x);
            System.out.println("-------------------------------------------------------------");
        }
    }
    public void stampaArchivioEliminazioni(Iscrizione[] candidatiEliminazione){
        System.out.println("----------------------------------------------------------------------------\n");
        System.out.printf("%-4s %4s %-15s %-15s %-20s %-12s %3s %-15s%n",
                    "IND",
                    "ID",
                    "NOME",
                    "COGNOME",
                    "CORSO",
                    "DATA",
                    "ETA",
                    "FASCIA"
        );
        System.out.println("----------------------------------------------------------------------------\n");
        int i = 0;
        for(Iscrizione x : candidatiEliminazione){
            System.out.printf("%-4d", i + 1);
            i++;
            System.out.print(x);
            System.out.println("-------------------------------------------------------------");
        }
    }
    
    
    public String eliminaIscrizione(String s){
        System.out.println(s);
        String cognome = input.nextLine();
        
        return cognome;
    }
    
    public String chiediIndice(String s){
        System.out.print(s);
        String indice = input.nextLine();
        
        return indice;
}
    
    public String menu(){
        System.out.println("Premi 1 per inserire le iscrizioni");
        System.out.println("Premi 2 per visualizzare le iscrizioni");
        System.out.println("Premi 3 per trovare una iscrizione, tramite nome ed eta");
        System.out.println("Premi 4 per eliminare una iscrizione");
        System.out.println("Premi 5 per uscire");
        System.out.print("Scelta: ");
        
        String scelta = input.nextLine();
        
        return scelta;
    }

}
