/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Professor extends Pessoa {

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }
    private String materia;

    public Professor(String nome, String cpf, String materia) {
        super(nome, cpf);
        this.materia = materia;
    }
    public void exibirInfo(){
        
        System.out.println("Nome do professor: " + this.getNome());
        System.out.println("Cpf: " + this.getCpf());
        System.out.println("Materia: " + this.getMateria() + "\n");
    }
    
}
