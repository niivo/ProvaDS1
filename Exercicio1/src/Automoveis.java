/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Automoveis extends Veiculo{

    String tpVeiculo;
    public Automoveis(String modelo, String placa, double capCarga, String tpVeiculo) {
        super(modelo, placa, capCarga);
        this.tpVeiculo=tpVeiculo;
    }
    public void exibirInfo(){
   System.out.println("Modelo do veiculo: " + this.getModelo());
   System.out.println("Emplacamento: " + this.getPlaca());
   System.out.println("Capacidade de carga: " + this.getCapCarga());
   System.out.println("Tipo de veiculo: " +tpVeiculo + "\n");
   
   }
}
