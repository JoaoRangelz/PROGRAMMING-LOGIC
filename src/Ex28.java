import java.util.Scanner;

public class Ex28 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do usuário//
        System.out.print("Digite um número: ");
        double num = resposta.nextDouble();

        //Lógica, Cálculo e saída//
        if (num >= 10 && num <= 20){
            System.out.print("ESTÁ DENTRO");
        } else{
            System.out.print("ESTÁ FORA");
        }

        resposta.close();
    }
}