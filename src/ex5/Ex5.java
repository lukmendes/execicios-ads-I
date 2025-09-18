package ex5;

import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o seu saldo médio do último ano: ");
        double saldoMedio = sc.nextDouble();

        if (saldoMedio >= 0 && saldoMedio <= 200) {
            System.out.println("Seu saldo médio é igual a: " + saldoMedio);
            System.out.println("Você não tem direito a nenhum crédito.");
        } else if (saldoMedio >= 200.01 && saldoMedio <= 400) {
            System.out.println("Seu saldo médio é igual a: " + saldoMedio);
            System.out.println("O crédito será igual a R$" + ((saldoMedio * 0.2) + saldoMedio));
        } else if (saldoMedio >= 400.01 && saldoMedio <= 600) {
            System.out.println("Seu saldo médio é igual a: " + saldoMedio);
            System.out.println("O crédito será igual a R$" + ((saldoMedio * 0.3) + saldoMedio));
        } else if (saldoMedio > 600) {
            System.out.println("Seu saldo médio é igual a: " + saldoMedio);
            System.out.println("O crédito será igual a R$" + ((saldoMedio * 0.4) + saldoMedio));
        } else {
            System.out.println("Esse valor não é válido.");
        }

        sc.close();
    }
}
