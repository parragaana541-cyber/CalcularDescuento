/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculardescuento;

/**
 *
 * @author Usuario
 */
public class CalcularDescuento {

    public static void main(String[] args) {
        double montoCompra =250.0;
        
        System.out.println("calculo de descuentos");
        System.out.println("Monto total de la compra"); 
        System.out.println("------");
        
        double descuento1 =CalcularDescuento(montoCompra);
        double MontoFinal1 = montoCompra - descuento1;
        
        System.out.println("Aplicar descuento por defecto (10%):");
        System.out.println("Valor del descuento: $" + descuento1);
        System.out.println("Monto final a pagar:$ " + MontoFinal1);
        System.out.println("------");
        
        double descuento2 = CalcularDescuento(montoCompra,15.0);
        double MontoFinal2 =montoCompra - descuento2;
        
        System.out.println("Aplicando descuento del 15%:");
        System.out.println("Valor del descuento: $" + descuento2);
        System.out.println("Monto final a pagar:$"+ MontoFinal2);
          
    }
public static double CalcularDescuento(double montoTotal){
    return CalcularDescuento(montoTotal, 10.0);
}
public static double CalcularDescuento(double montoTotal,double porcentajeDescuento){
    
    return (montoTotal * porcentajeDescuento)/250.0;
}
}
        

