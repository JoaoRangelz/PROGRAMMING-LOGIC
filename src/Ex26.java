import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Ex26 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);
        Locale Brasil = new Locale("pt", "BR");
        NumberFormat real = NumberFormat.getCurrencyInstance(Brasil);

        //entrada do Usuário//
        double valorImovel;
        double salario;
        int prazo;

        while (true) {
            System.out.print("Digite o valor do Imóvel: ");
            valorImovel = resposta.nextDouble();

            if (valorImovel > 0 ) {
                break;
            } else {
                System.out.println("======================\nValor Inválido, tente novamente!");
            }
        }

        while (true) {
            System.out.print("Digite o seu salário: ");
            salario = resposta.nextDouble();

            if (salario > 0 ) {
                break;
            } else {
                System.out.println("======================\nValor Inválido, tente novamente!");
            }
        }

        while (true) {
            System.out.print("Digite o prazo de pagamento: ");
            prazo = resposta.nextInt();

            if (prazo > 0 ) {
                break;
            } else {
                System.out.println("======================\nValor Inválido, tente novamente!");
            }
        }

        //Lógica e Cálculo//
        double prestacao = valorImovel / (prazo * 12);
        double limite = (salario * 30) / 100;
        String resultado;

        if (prestacao <= limite){
            resultado = "APROVADO";
        } else {
            resultado = "REPROVADO";
        }

        //Saída//
        System.out.println("\n=======================================");
        System.out.println("Valor do Imóvel: " + real.format(valorImovel));
        System.out.println("Salário: " + real.format(salario));
        System.out.println("Prazo: " + prazo + " anos");
        System.out.println("\nPrestação: " + real.format(prestacao));
        System.out.println("Limite: " + real.format(limite));
        System.out.println("Resultado: " + resultado);
        System.out.println("=======================================");

        resposta.close();
    }
}
