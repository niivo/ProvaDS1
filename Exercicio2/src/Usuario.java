/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Usuario {
    
    private String nome;
    private String tpUsuario;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTpUsuario() {
        return tpUsuario;
    }

    public void setTpUsuario(String tpUsuario) {
        this.tpUsuario = tpUsuario;
    }

    public Usuario(String nome, String tpUsuario) {
        this.nome = nome;
        this.tpUsuario = tpUsuario;
    }
    
    public void calcPrazoDev(){
        
        if(tpUsuario == "Professor"){
            System.out.println("O prazo de devolucao sao 30 dias! \n");
        }
        else if(tpUsuario =="Aluno"){
            System.out.println("O prazo de devolucao sao 15 dias! \n");
        }
        else if(tpUsuario == "Visitante"){
            System.out.println("O prazo de devolucao sao 7 dias! \n");
        }
    }
    public void exibirInfo(){
        System.out.print("Nome de usuario: " + this.getNome() +"\n");
        System.out.print("Tipo de conta: " + this.getTpUsuario()+ "\n");
    }
}
