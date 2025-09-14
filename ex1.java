import java.util.Scanner;
public class ex1 {
    public static void main(String[] ars){
        System.out.println("\nDigite um numero, correspondente ao dia da semana que voce deseja:\n ");
        System.out.println(" 1- Domingo:");
        System.out.println(" 2- Segunda-Feira:");
        System.out.println(" 3- Terça-Feira:");
        System.out.println(" 4- Quarta-Feira:");
        System.out.println(" 5- Quinta-feira:");
        System.out.println(" 6- Sexta-Feira:");
        System.out.println(" 7- Sabado:");

        Scanner entrada = new Scanner(System.in);
        int dias = entrada.nextInt();

        switch (dias) {
            case 1:
                System.out.println("Voce escolheu o domingo:");
                break;
            case 2:
                System.out.println("Voce escolheu a Segunda-Feira:");
                break;
            case 3:
                System.out.println("Voce escolheu a Terça-Feira:");
                break;
            case 4:
                System.out.println("Voce escolheu a Quarta-Feira:");
                break;
            case 5:
                System.out.println("Voce escolheu a Quinta-feira:");
                break;
            case 6:
                System.out.println("Voce escolheu a Sexta-Feira:");
                break;
            case 7:
                System.out.println("Voce escolheu o Sabado:");
                break;
            default:
                System.out.println("Dia invalido");
        }


    }
}
