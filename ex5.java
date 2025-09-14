import java.util.Scanner;
public class ex5 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("\nDigite o primeiro numero:\n");
        double num1 = entrada.nextDouble();

        System.out.println("\nDigite o segundo numero:\n");
        double num2 = entrada.nextDouble();

        System.out.println("\nEscolha uma opção:");
        System.out.println("[M] média entre os numeros digitados:");
        System.out.println("[S] diferença do maior pelo menor:");
        System.out.println("[P] produto entre os numeros digitados:");
        System.out.println("[D] divisão do primeiro pelo segundo:");
        char opcao = entrada.next().toUpperCase().charAt(0);

        switch (opcao){
            case 'M':
                double media = (num1+num2)/2;
                System.out.println("A media entre os numeros é :" +media);
                break;
            case 'S':
                double diferenca = Math.abs(num1-num2);
                System.out.println("A diferença entre os numeros é :" +diferenca);
                break;
            case 'P':
                double produto = num1*num2;
                System.out.println("O produto entre os numeros é :" +produto);
                break;
            case 'D':
                double divisao = num1/num2;
                System.out.println("A divisão entre os numeros é :" +divisao);
                break;
            default:
                System.out.println("Calculo invalido:");
        }
    }
}
