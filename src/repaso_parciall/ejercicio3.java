
package repaso_parciall;
import java.util.Scanner;

/**
 *
 * @author Jonatan
 */
public class ejercicio3 {
    public static void main(String[] args) {
        double km, alt,imc;
        Scanner lectura = new Scanner(System.in);
        System.out.println("Calcular masa corporal");
        System.out.println("Ingrese su peso en kilogramos");
        km = lectura.nextDouble();
        System.out.println("Ingrese su altura");
        alt = lectura.nextDouble();
        imc=km/(alt*alt);
        if(imc<16){
            System.out.println("Criterio de entrar al hospital < 16");
        }else if(imc>16 & imc<=17){
            System.out.println("Infrapeso entre 16 y 17");
        }else if(imc>17 & imc<=18){
            System.out.println("Bajo de peso entre 17 y 18");
        }else if(imc>18 & imc<=25){
            System.out.println("Peso normal entre 18 y 25");
        }else if(imc>25 & imc<=30){
            System.out.println("Sobre peso entre 25 y 30");
        }else if(imc>30 & imc<=35){
            System.out.println("Sobrepeso cronico entre 30 y 35");
        }else if(imc>35 & imc<=40){
            System.out.println("Obesidad premorbida entre 35 y 40");
        }else if(imc>40){
            System.out.println("Obesidad morbida mayor a 40");
        }
    }
    
}
