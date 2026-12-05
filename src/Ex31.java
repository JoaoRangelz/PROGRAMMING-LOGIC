import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Ex31 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);
        Locale Brasil = new Locale("pt", "BR");
        NumberFormat real = NumberFormat.getCurrencyInstance(Brasil);

        //Verificação de idade//
        int idade;
        while (true) {
            System.out.print("Digite sua idade: ");
            if (resposta.hasNextInt()) {
                idade = resposta.nextInt();

                if (idade >= 1 && idade <= 120)
                    break;
            } else {
                resposta.next();
            }
            System.out.println("Inválido, tente novamente: ");
        }

        //Verificação de estudante//
        String estudante;
        while (true) {
            System.out.print("Você é estudante?: ");
            estudante = resposta.next();

            if (estudante.equalsIgnoreCase("sim")) {
                break;
            } else if (estudante.equalsIgnoreCase("não")) {
                break;
            } else {
                System.out.println("Resposta Inválida: ");
            }
        }

        //Lógica para meia entrada//
        double valorIngresso;

        if (idade < 12 || idade >= 60 || estudante.equalsIgnoreCase("sim")) {
            valorIngresso = (30 * 0.50);
        } else {
            valorIngresso = 30.00;
        }

        //Saída//
        System.out.println("\n============================");
        System.out.println("Idade: " + idade);
        System.out.println("Estudante: " + estudante);
        System.out.println("\nValor do Ingresso: " + real.format(valorIngresso));
        System.out.println("============================");

        resposta.close();
    }
}
