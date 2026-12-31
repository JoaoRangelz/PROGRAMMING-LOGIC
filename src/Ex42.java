import java.util.Scanner;

public class Ex42 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do usuário, Lógica e Saída//
        System.out.println("Digite 5 números: ");
        double num;
        double soma = 0;
        for (int i = 1; i <= 5; i++) {
            while (true) {
                if (resposta.hasNextDouble()) {
                    num = resposta.nextDouble();
                    break;
                } else {
                    resposta.next();
                }
                System.out.println("Resposta Inválida");
            }
            soma = num + soma;
        }
        System.out.println("Soma: " + soma);

        resposta.close();
    }
}
