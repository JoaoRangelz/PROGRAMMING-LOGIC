import java.util.Scanner;

public class Ex27 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do usuário//
        System.out.print("Digite um número: ");
        int num = resposta.nextInt();

        //Conversão de números negativos para positivos//
        int temp = Math.abs(num);

        //Lógica, Cálculo e Saída//
        if (temp % 3 == 0 && temp % 5 ==0){
            System.out.print("Divisível por 3 e por 5");
        } else if (temp % 3 == 0) {
            System.out.print("Divisível apenas por 3");
        } else if (temp % 5 == 0) {
            System.out.print("Divisível apenas por 5");
        } else {
            System.out.print("Não divisível por 3 nem 5");
        }

        resposta.close();
    }
}
