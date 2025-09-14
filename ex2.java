import java.util.Scanner;
public class ex2 {
    public static void main(String[] ars){
        System.out.println("\ninsira o numero correspondente ao seu mes de aniversario:\n");
        Scanner entrada = new Scanner(System.in);
        int mes = entrada.nextInt();

        switch (mes){
            case 1:
                System.out.println("Parabens, voce faz aniversario em Janeiro!!");
                break;
            case 2:
                System.out.println("Parabens, voce faz aniversario em Fevereiro!!");
                break;
            case 3:
                System.out.println("Parabens, voce faz aniversario em Março!!");
                break;
            case 4:
                System.out.println("Parabens, voce faz aniversario em Abril!!");
                break;
            case 5:
                System.out.println("Parabens, voce faz anivcersario em Maio!!");
                break;
            case 6:
                System.out.println("Parabens, voce faz aniversario em Junho!!");
                break;
            case 7:
                System.out.println("Parabens, voce faz aniversario em Julho!!");
                break;
            case 8:
                System.out.println("Parabens, voce faz aniversario em Agosto!!");
                break;
            case 9:
                System.out.println("Parabens, voce faz aniversario em Setembro!!");
                break;
            case 10:
                System.out.println("Parabens, voce faz aniversario em Outubro!!");
                break;
            case 11:
                System.out.println("Parabens, voce faz aniversario em Novembro!!");
                break;
            case 12:
                System.out.println("Parabens, voce faz aniversario em Dezembro!!");
                break;
            default:
                System.out.println("Mes invalido!!");

        }

    }
}
