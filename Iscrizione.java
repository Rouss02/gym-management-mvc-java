/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.mycompany.e_19_06_2026;

/**
 * component della struct, non un passaggio di parametri,
 * i record in Java sono immutabili per design, sono automaticamente privati e final, 
 * sono immodificabili
 * Iscrizione i = new Iscrizione();
 * l'accessor e' i.nome(), non ho gli accessor get/set senno avrei avuto i.getNome()
 * il record definisce automaticamente, da solo, equals, hashCode, e toString e sono final
 *
 * @author HP
 */
public record Iscrizione(
        int id, 
        String nome, 
        String cognome, 
        String corso,
        String data,
        int eta,
        String fascia
        ) implements Comparable<Iscrizione>{ 
    
    @Override
        public int compareTo(Iscrizione o){
            int r = this.cognome().compareTo(o.cognome());
            if(r == 0){
                r = this.corso().compareTo(o.corso());
            }
            
            return r; //lo restituisco perche devo fare arrays.sorth
        }
    @Override
        public String toString(){
            StringBuilder sb = new StringBuilder();
            
            sb.append(String.format("%4d %-15s %-15s %-20s %-12s %3d %-15s%n", 
                    id(),
                    nome(),
                    cognome(),
                    corso(),
                    data(),
                    eta(),
                    fascia()
            ));
            
            return sb.toString();
        }
}
