import java.util.Scanner;

public class Ex41 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do User//
        int num;
        while (true) {
            System.out.print("Digite um número maior ou igual a 2: ");
            if (resposta.hasNextInt()) {
                num = resposta.nextInt();

                if (num >= 2) break;
            } else {
                resposta.next();
            }
            System.out.println("Inválido");
        }

        //Lógica//
        int anterior = 0;
        System.out.println(anterior);
        int atual = 1;
        System.out.println(atual);

        for (int i = 3; num >= i; i++) {
            int proximo = atual + anterior;
            System.out.println(proximo);
            anterior = atual;
            atual = proximo;
        }

        resposta.close();
    }
}