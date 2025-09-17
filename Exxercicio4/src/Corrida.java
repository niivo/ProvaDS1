/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Corrida {
    private double distanciaPercorrida;
    private double tarifaBase;
    private double multiplicadorTarifa;

    public double getDistanciaPercorrida() {
        return distanciaPercorrida;
    }

    public void setDistanciaPercorrida(double distanciaPercorrida) {
        this.distanciaPercorrida = distanciaPercorrida;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public double getMultiplicadorTarifa() {
        return multiplicadorTarifa;
    }

    public void setMultiplicadorTarifa(double multiplicadorTarifa) {
        this.multiplicadorTarifa = multiplicadorTarifa;
    }

    public Corrida(double distanciaPercorrida, double tarifaBase, double multiplicadorTarifa) {
        this.distanciaPercorrida = distanciaPercorrida;
        this.tarifaBase = tarifaBase;
        this.multiplicadorTarifa = multiplicadorTarifa;
    }
    public void calcularValorTotal(){
        //dP * (tB * mT)
        double valorTotal = tarifaBase * (multiplicadorTarifa * distanciaPercorrida); 
        System.out.println("O Valor Total sera: " + valorTotal + "\n" + "\n" + "Segue os procedimentos: ");
        
    }
    
    public void exibirInfo(){
   System.out.println("Tarifa base: " + this.getTarifaBase());
   System.out.println("Distancia percorrida: " + this.distanciaPercorrida);
   System.out.println("Multiplicador tarifa: " + this.multiplicadorTarifa + "\n" + "\n" + "\n");
   
   
    }
}
