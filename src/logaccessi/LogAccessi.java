/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package logaccessi;

import java.io.IOException;

/**
 *
 * @author zxt02
 */
public class LogAccessi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        Gestore g = new Gestore("LogAccessi.csv");
        
        g.leggiFile();
        g.numAccessiFail();
        g.IPsospetti();
    }
    
}
