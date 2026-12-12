import java.util.Scanner;

public class Ex37 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do Usuário//
        int tabuada;
        while (true){
            System.out.print("Digite um número: ");
            if (resposta.hasNextInt()){
                tabuada = resposta.nextInt();
                break;
            } else {
                resposta.next();
            }
            System.out.println("Inválido");
        }

        //Lógica e Saída//
        int resultado;

        for (int i = 1; i <= 10; i++) {
            resultado = tabuada * i;
            System.out.println(tabuada + " x " + i + " = " + resultado);
        }

        resposta.close();
    }
}
