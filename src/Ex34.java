import java.util.Scanner;

public class Ex34 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do User//
        int n;

        while (true) {
            System.out.print("Digite um número: ");

            if (resposta.hasNextInt()) {
                n = resposta.nextInt();

                if (n >= 1) break;
            } else {
                resposta.next();
            }
            System.out.println("Inválido!");
        }

        //Looping//
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

        resposta.close();
    }
}
