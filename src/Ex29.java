import java.util.Scanner;

public class Ex29 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //Entrada do usuário//
        int num;

        while (true) {
            System.out.print("Digite um número de 1 a 7: ");
            num = resposta.nextInt();

            if (num >= 1 && num <= 7){
                break;
            } else {
                System.out.println("Opção Inválida, tente novamente!");
            }
        }

        //Lógica e Saída//
            switch (num) {
                case 1:
                    System.out.print("SEGUNDA");
                    break;
                case 2:
                    System.out.print("TERÇA");
                    break;
                case 3:
                    System.out.print("QUARTA");
                    break;
                case 4:
                    System.out.print("QUINTA");
                    break;
                case 5:
                    System.out.print("SEXTA");
                    break;
                case 6:
                    System.out.print("SÁBADO");
                    break;
                case 7:
                    System.out.print("DOMINGO");
                    break;
                default:
                    break;
            }

        resposta.close();
    }
}
