/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logaccessi;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author zxt02
 */
public class Accesso {
    private String nome, ip;
    private LocalDateTime timestamp;
    private boolean esito;
    
    public Accesso(String line){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String[] dati = line.split(",");
        timestamp = LocalDateTime.parse(dati[0], formatter);
        nome = dati[1];
        ip = dati[2];
        esito = checkEsito(dati[3]);
    }
    
    public boolean checkEsito(String e){
        if(e.equals("OK")){
            return true;
        }
        return false;
    }
    
    public String getNome(){
        return nome;
    }
    
    public boolean getEsito(){
        return esito;
    }
    
    public String getIP(){
        return ip;
    }
}
