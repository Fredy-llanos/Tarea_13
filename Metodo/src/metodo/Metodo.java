/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package metodo;

/**
 *
 * @author PC
 */
public class Metodo {

    /**
     * @param args the command line arguments
     */
   public static void main(String[] args) {
        double p = 10.50;
        int c = 3;

        // Llamada al método y almacenamiento del retorno
        double resultado = calcularTotal(p, c); 

        // 5. Mostrar el resultado en consola
        System.out.println("El total de la compra es: " + resultado);
    }

    // 1. DECLARE UN MÉTODO (public static double ...)
    // 2. RECIBE DOS PARÁMETROS (double precio, int cantidad)
    public static double calcularTotal(double precio, int cantidad) {
        
        // 3. REALIZA UN CÁLCULO
        double total = precio * cantidad;

        // 4. RETORNA UN RESULTADO
        return total; 
    }
}
