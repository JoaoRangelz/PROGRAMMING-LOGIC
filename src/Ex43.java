import java.util.Scanner;

public class Ex43 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do usuário e Lógica//
        System.out.println("Digite 10 notas: ");
        double num;
        double soma = 0;
        for (int i = 1; i <= 10; i++) {
            while (true) {
                if (resposta.hasNextDouble()) {
                    num = resposta.nextDouble();

                    if (num >= 0 && num <= 10) break;
                } else {
                    resposta.next();
                }
                System.out.println("Resposta Inválida");
            }
            soma = num + soma;
        }
        double media = soma / 10;

        //Saída//
        System.out.println("Média: " + media);

        resposta.close();
    }
}