import java.util.Scanner;

public class Ex40 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do User//
        int num;
        while (true){
            System.out.print("Digite um número entre 0 e 12: ");
            if (resposta.hasNextInt()){
                num = resposta.nextInt();

                if (num >= 0 && num <=12)break;
            } else {
                resposta.next();
            }
            System.out.println("Inválido");
        }

        //Lógica//
        int acumulador = 1;
        for (int i = 1; i <= num; i++) {
            acumulador = acumulador * i;
        }
            System.out.println(acumulador);

        resposta.close();
    }
}