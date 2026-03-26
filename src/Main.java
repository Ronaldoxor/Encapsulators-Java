import java.util.*;

public class Main {
    public static void main(String[] args) {
        ContaCorrente conta = new ContaCorrente();
        conta.setNomeTitular("Ronaldo");
        conta.depositar(1000);

        System.out.println("Saldo: " + conta.getSaldo());
        System.out.println("Titular: " + conta.getNomeTitular());

        conta.sacar(500);
        System.out.println("Saldo: " + conta.getSaldo());

        conta.setNomeTitular("Walter White");
        System.out.println("Titular: " + conta.getNomeTitular());
    }
}