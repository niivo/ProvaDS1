/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class main {
    public static void main(String[] args){
        
        /*
        private double distanciaPercorrida;
    private double tarifaBase;
    private double multiplicadorTarifa;
        */
        System.out.println("Viagem para: Jd Sao Carlos");
        Corrida c1 = new Corrida(10.3, 10.0, 5);
        c1.calcularValorTotal();
        c1.exibirInfo();
        
        System.out.println("Viagem para: Ermelino Matarazzo");
        Corrida c2 = new Corrida(8.3, 10.0, 2.0);
        c2.calcularValorTotal();
        c2.exibirInfo();
        
        System.out.println("Viagem para: Sao Miguel do Guama");
        Corrida c3 = new Corrida(5.3, 10.0, 4.0);
        c3.calcularValorTotal();
        c3.exibirInfo();
    }
}
