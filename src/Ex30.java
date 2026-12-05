import java.util.Scanner;

public class Ex30 {
    public static void main(String[] args) {
        Scanner resposta = new Scanner(System.in);

        //entrada do Usuário//
        int mes;
        while (true) {
            System.out.print("Escolha um mês de 1 à 12: ");
            mes = resposta.nextInt();

            if (mes >= 1 && mes <= 12) {
                break;
            } else {
                System.out.println("Mês Inválido, tente novamente: ");
            }
        }

        int ano;
        while (true) {
            System.out.print("Escolha um Ano: ");
            ano = resposta.nextInt();

            if (ano >= 1){
                break;
            } else {
                System.out.println("Ano Inválido, tente novamente: ");
            }
        }

        //Lógica de dias do mês//
        int diasMes;

        if (mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12){
            diasMes = 31;
        } else if (mes == 2){
            if (ano % 400 == 0 || (ano % 4 == 0 && ano % 100 != 0)){
                diasMes = 29;
            } else {
                diasMes = 28;
            }
        } else {
            diasMes = 30;
        }

        //Saída//
        System.out.println("\n============================================");
        System.out.println("Mês: " + mes);
        System.out.println("Ano: " + ano);
        System.out.println("Dias no mês: " + diasMes);
        System.out.print("=============================================");

        resposta.close();
    }
}
