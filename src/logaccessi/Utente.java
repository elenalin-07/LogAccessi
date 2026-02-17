/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logaccessi;

/**
 *
 * @author lin.elena
 */
public class Utente {
    private String nome;
    private int nAccessiOk, nAccessiFail;
    
    public Utente(String n){
        nAccessiOk = 0;
        nAccessiFail = 0;
        nome = n;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void addNAccessiOk(){
        nAccessiOk++;
    }
    
    public void addNAccessiFail(){
        nAccessiFail++;
    }
    
    public int getNAccessiOk(){
        return nAccessiOk;
    }
    
    public int getNAccessiFail(){
        return nAccessiFail;
    }
    
}
