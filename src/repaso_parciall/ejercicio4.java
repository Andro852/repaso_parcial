
package repaso_parciall;
import java.util.Scanner;

/**
 *
 * @author Jonatan
 */
public class ejercicio4 {
    public static void main(String[] args) {
        double nota = 0, nota1 = 0, nota2 = 0, nota3 = 0, sumatot = 0;
        int i, cont1 = 0, cont2 = 0, cont3 = 0, totaln = 0;
        Scanner lectura = new Scanner(System.in);
        for(i=1;i<16;i++){
            System.out.println("Ingrese nota "+i+": ");
            nota = lectura.nextDouble();
            
             if (nota >= 0 && nota <= 40) {
                cont1 = cont1 + 1;
                nota1 = nota1 + nota;
            } else if (nota >= 41 && nota <= 70) {
                cont2 = cont2 + 1;
                nota2 = nota2 + nota;
            } else if (nota >= 71 && nota <= 100) {
                cont3 = cont3 + 1;
                nota3 = nota3 + nota;
            }
            sumatot = sumatot + nota;
            totaln = totaln + 1;
        }
        System.out.println("Notas entre 0 y 40: "+cont1);
        System.out.println("Notas entre 41 y 70: " + cont2);
        System.out.println("Notas entre 71 y 100: " + cont3);
        
        System.out.println("Suma de notas entre 0 y 40: "+nota1);
        System.out.println("Suma de notas entre 41 y 70: " + nota2);
        System.out.println("Suma de notas entre 71 y 100: " + nota3);
        
        System.out.println("Total de notas ingresadas: " + totaln);
        System.out.println("Suma total de notas: " + sumatot);
        
        if (nota3 > 0) {
            System.out.println("Promedio notas 71-100: " + (nota3 / cont3));
        }else {
            System.out.println("Promedio notas 71-100: 0");
        }
        System.out.println("Promedio de todas las notas"+(sumatot/totaln));
    }
    
}
