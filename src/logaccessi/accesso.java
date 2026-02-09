/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logaccessi;

/**
 *
 * @author zxt02
 */
public class accesso {
    String username, ip, timestamp;
    boolean esito;
    
    public accesso(String line){
        String[] dati = line.split(",");
        timestamp = dati[0];
        username = dati[1];
        ip = dati[2];
        esito = checkEsito(dati[3]);
    }
    
    public boolean checkEsito(String e){
        if(e.equals("OK")){
            return true;
        }
        return false;
    }
}
