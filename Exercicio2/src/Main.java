/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args) {
        
    Usuario u1 = new Usuario("Pedro", "Professor");
    u1.exibirInfo();
    u1.calcPrazoDev();
    
    Usuario u2 = new Usuario("Maria", "Aluno");
    u2.exibirInfo();
    u2.calcPrazoDev();
    
    Usuario u3 = new Usuario("Willian", "Visitante"); 
    u3.exibirInfo();
    u3.calcPrazoDev();    
    }
}
