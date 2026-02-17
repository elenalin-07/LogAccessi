/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logaccessi;

import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author zxt02
 */
public class Gestore {
    FileManager fg;
    ArrayList<Accesso> accessi;
    ArrayList<Utente> utenti;
    
    public Gestore(String filePath){
        fg = new FileManager(filePath);
        accessi = new ArrayList<>();
        utenti = new ArrayList<>();
    }
    
    public void leggiFile() throws IOException{
        Accesso a;
        ArrayList<String> lines = fg.readFile();
        for(String line : lines){
            a = new Accesso(line);
            accessi.add(a);
        }
        accessi.remove(0);
    }
    
    public boolean checkIfEsiste(String nome){
        for(Utente u : utenti){
            if(u.getNome().equals(nome)){
                return true;
            }
        }
        return false;
    }
    
    public void addUtente(){
        Utente u;
        String nome;
        for(Accesso a : accessi){
            nome = a.getNome();
            if(!checkIfEsiste(nome)){
                u = new Utente(nome);
                utenti.add(u);
            }
        }
    }
    
    public void numAccessiFail(){
        addUtente();
        
        for(Utente u : utenti){
            for(Accesso a : accessi){
                if(a.getNome().equals(u.getNome()) && !a.getEsito()){
                    u.addNAccessiFail();
                }
            }
        }
        
        for(Utente u: utenti){
            System.out.println("nome: " + u.getNome() + " il numero di accessi fail : " + u.getNAccessiFail());
        }
    }
    
    public void IPsospetti(){
        ArrayList<String> ipEsitoFail = new ArrayList<>();
        for(Accesso a : accessi){
            if(!a.getEsito()){
                ipEsitoFail.add(a.getIP());
            }
        }
        
        int n;
        ArrayList<String> ipSospetti = new ArrayList<>();
        n = 0;
        for(String ip1 : ipEsitoFail){
            for(String ip2 : ipEsitoFail){
                if(ip1 == ip2){
                    n++;
                }
            }
            if(n>2){
                if(!ipSospetti.contains(ip1)){
                    ipSospetti.add(ip1);
                }
            }
        }
        
        System.out.println("ip sospetti:");
        for(String ip : ipSospetti){
            System.out.println(ip);
        }
    }
}
