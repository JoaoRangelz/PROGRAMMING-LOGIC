import java.util.Scanner;

public class Ex38{
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do Usuário//
        int tabuada;
        while(true) {
            System.out.print("Digite um número: ");
            if(resposta.hasNextInt()) {
                tabuada = resposta.nextInt();
                break;
            } else{
                resposta.next();
            }
            System.out.println("Inválido");
        }

        //Entrada 2//
        int num_Inicio;
        while(true) {
            System.out.print("Digite o número inicial: ");
            if(resposta.hasNextInt()) {
                num_Inicio = resposta.nextInt();
                break;
            } else{
                resposta.next();
            }
            System.out.println("Inválido");
        }

        //Entrada 3//
        int num_Final;
        while(true) {
            System.out.print("Digite o número final: ");
            if(resposta.hasNextInt()) {
                num_Final = resposta.nextInt();
                break;
            } else{
                resposta.next();
            }
            System.out.println("Inválido");
        }

        //Lógica e Saída//
        int resultado;

        if(num_Inicio <= num_Final) {
            for(int i = num_Inicio; num_Final >= i; i++) {
                resultado = tabuada * i;
                System.out.println(tabuada + " x "+ i + " = "+ resultado);
            }
        } else{
            for(int i = num_Inicio; num_Final <= i; i--) {
                resultado = tabuada * i;
                System.out.println(tabuada + " x "+ i + " = "+ resultado);
            }
        }

        resposta.close();
    }
}