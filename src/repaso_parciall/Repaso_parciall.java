
package repaso_parciall;
import java.util.Scanner;

/**
 *
 * @author Jonatan
 */
public class Repaso_parciall {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double sue;
        int i;
        Scanner lectura = new Scanner(System.in);
        for(i=1;i<16;i++){
        System.out.println("Ingrese el sueldo "+i+": ");
        sue = lectura.nextDouble();
        if (sue > 7000) {
                System.out.println("Excelente sueldo");
            } else if (sue >= 4000 && sue <= 7000) {
                System.out.println("Sueldo Bueno");
            } else if(sue<4000){
                System.out.println("Necesita un aumento");
            }
    }
    
 }
    
}
