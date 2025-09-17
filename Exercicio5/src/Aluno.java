/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Aluno extends Pessoa{
    private String matricula;

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Aluno(String nome,String cpf, String matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }
    
    public void exibirInfo(){
       
        System.out.println("Nome do aluno: " + this.getNome());
        System.out.println("Cpf: " + this.getCpf());
        System.out.println("Matricula: " + this.getMatricula() + "\n");
    }
    
    
}
