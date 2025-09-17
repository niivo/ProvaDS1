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
    System.out.println("------------Escola-----------");
    System.out.println("------------Alunos----------- \n");
    Aluno a1 = new Aluno("Paulo","27512994120","1232723");
    a1.exibirInfo();
    
    Aluno a2 = new Aluno("Guilherme","23412445123", "512391");
    a2.exibirInfo();

    System.out.print("------Professores------- \n" );
    Professor p1 = new Professor("Rodlindo","28391649","Programação");
    p1.exibirInfo();
    
    Professor p2 = new Professor("Luana", "124612834", "Portugues");
    p2.exibirInfo();
      
    }
}
