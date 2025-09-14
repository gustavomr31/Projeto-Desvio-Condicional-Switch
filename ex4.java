import java.util.Scanner;
public class ex4 {
    public static void main(String[] args){

        Scanner entrada = new Scanner(System.in);
        System.out.println("\nDigite seu salario:\n");
       double salario = entrada.nextDouble();

        System.out.println("\nDigite seu plano de trabalho:\n");
        char plano = entrada.next().toUpperCase().charAt(0);


        double soma1 = (salario*0.10+salario);
        double soma2 = salario*0.15+salario;
        double soma3 = salario*0.20+salario;


        switch (plano){
            case 'A':
                System.out.println("Seu novo salario é:" +soma1);
                break;
            case 'B':
                System.out.println("Seu novo salario é:" +soma2);
                break;
            case 'C':
                System.out.println("Seu novo salario é" +soma3);
                break;
            default:
                System.out.println("Plano invalido!");

        }

    }
}
