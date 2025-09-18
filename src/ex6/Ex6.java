package ex6;

import java.util.Scanner;

public class Ex6 {
    public static void calcBilhetes(double valorPago, int valorBilhetes) {
        int quantBilhetes = (int) (valorPago / valorBilhetes);
        double troco = valorPago - (valorBilhetes * quantBilhetes);
        System.out.println("A quantidade de bilhetes possíveis é: " + quantBilhetes);
        System.out.printf("O troco a ser recebido é: R$ %.2f", troco);
    }

    public static void main(String[] args) {
        int valorBilhetes = 0;
        Scanner scan = new Scanner(System.in);

        System.out.println("""
                Digite o tipo de bilhete comprado:
                1 - Bilhete Unitário;
                2 - Bilhete Duplo;
                3 - Bilhete de 10 Viagens;""");
        int tipoBilhetes = scan.nextInt();

        System.out.println("Insira o valor pago por você: ");
        double valorPago = scan.nextDouble();

        if (valorPago > 0) {
            switch (tipoBilhetes) {
                case 1:
                    valorBilhetes = 2;
                    calcBilhetes(valorPago, valorBilhetes);
                    break;
                case 2:
                    valorBilhetes = 3;
                    calcBilhetes(valorPago, valorBilhetes);
                    break;
                case 3:
                    valorBilhetes = 12;
                    calcBilhetes(valorPago, valorBilhetes);
                    break;
                default:
                    System.out.println("Tipo de bilhete não reconhecido.");
            }
        } else {
            System.out.println("Valor não reconhecido.");
        }

        scan.close();
    }
}
