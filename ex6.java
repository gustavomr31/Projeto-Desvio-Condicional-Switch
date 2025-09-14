import java.util.Scanner;
public class ex6 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("\n===== Bem-vindo a lanchonete =====\n");
        System.out.println("Segue o cardapio:");
        System.out.println("Codigo     Produto            Preço ");
        System.out.println(" 100       Cachorro Quente   R$ 1,20     ");
        System.out.println(" 101       Bauru Simples     R$ 1,30     ");
        System.out.println(" 102       Bauru com ovo     R$ 1,50     ");
        System.out.println(" 103       Hamburguer        R$ 1,20     ");
        System.out.println(" 104       Cheeseburguer     R$ 1,30     ");
        System.out.println(" 105       Refrigerante      R$ 1,00     ");

        System.out.println("\n Digite o codigo do produto desejado:");
        int codigo = entrada.nextInt();

        System.out.println("Digite a quantidade do produto:");
        int quantidade = entrada.nextInt();

        double preco = 0;
        String produto = "";

        switch (codigo) {
            case 100:
                produto = "Cachorro Quente";
                preco = 1.20;
                break;
            case 101:
                produto = "Bauru Simples";
                preco = 1.30;
                break;
            case 102:
                produto = "Bauru com ovo";
                preco = 1.50;
                break;
            case 103:
                produto = "Hamburguer";
                preco = 1.20;
                break;
            case 104:
                produto = "Cheeseburguer";
                preco = 1.30;
                break;
            case 105:
                produto = "Refrigerante";
                preco = 1.00;
                break;
            default:
                System.out.println("Código inválido!");
        }
                double total = preco * quantidade;

                System.out.println("Produto: " + produto );
                System.out.println("Quantidade: " + quantidade);
                System.out.printf("Valor total: R$ %.2f%n", total);






    }
}
