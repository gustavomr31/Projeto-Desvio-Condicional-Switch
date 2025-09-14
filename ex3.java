import java.util.Locale;
import java.util.Scanner;
public class ex3 {
    public static void main(String[] args){
        System.out.println("\nInforme qual periodo voce estuda:\n ");
        System.out.println("[M] Para matutino:");
        System.out.println("[V] Para vespertino:");
        System.out.println("[N] Para noturno:");

        Scanner entrada = new Scanner(System.in);
        char periodo = entrada.next().toUpperCase().charAt(0);

        switch (periodo){

            case 'M':
                System.out.println("Bom-Dia!");
                break;
            case 'V':
                System.out.println("Boa-Tarde!");
                break;
            case 'N':
                System.out.println("Boa-Noite!");
                break;
            default:
                System.out.println("Periodo invalido!");
        }
    }
}
