
package repaso_parciall;
import java.util.Scanner;

/**
 *
 * @author Jonatan
 */
public class ejercicio2 {
    public static void main(String[] args) {
        double lit, pl,tot;
        char tip;
        Scanner lectura = new Scanner(System.in);
        System.out.println("Ingrese el tipo de gasolina");
        System.out.println(" Clave  Tipo    Precio/Litro");
        System.out.println("   A    Magna        7      ");
        System.out.println("   B    Premium      7.50   ");
        System.out.println("   C    Disell       5      ");
        tip = lectura.next().toLowerCase().charAt(0);
      
        System.out.println("Ingrese la cantidad de litros");
        lit = lectura.nextDouble();
        
        if(tip == 'a'){
            pl=7;
            tot=lit*pl;
            System.out.println("Tipo magna");
            System.out.println("Total: "+tot);
        }else if(tip == 'b'){
            pl=7.50;
            tot=lit*pl;
            System.out.println("Tipo premium");
            System.out.println("Total: "+tot);
        }else if(tip == 'c'){
            pl=5;
            tot=lit*pl;
            System.out.println("Tipo disell");
            System.out.println("Total: "+tot);
        }
        
    }
    
}
