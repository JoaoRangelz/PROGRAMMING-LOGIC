import java.util.Scanner;

public class Ex39 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do User//
        int N;
        while (true) {
            System.out.print("Digite um número: ");
            if (resposta.hasNextInt()) {
                N = resposta.nextInt();

                if (N >= 1) break;
            } else {
                resposta.next();
            }
            System.out.println("Inválido");
        }

        //Lógica//
        int soma = 0;
        for (int i = 1; i <= N; i++) {
            soma = soma + i;
        }

        //Saída//
        System.out.println("\n=============\nN: " + N);
        System.out.println("Soma: " + soma + "\n=============");

        resposta.close();
    }
}