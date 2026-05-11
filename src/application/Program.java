package application;

import model.entities.Account;
import model.exceptions.DomainException;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account data:");

        System.out.print("Number: ");
        int accountNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Holder: ");
        String accountHolder = sc.nextLine();

        System.out.print("Initial Balance: $");
        Double accountBalance = sc.nextDouble();

        System.out.print("Withdraw Limit: $");
        Double accountWithdrawLimit = sc.nextDouble();
        System.out.println();


        Account acc = new Account(accountNumber, accountHolder, accountBalance, accountWithdrawLimit);


        System.out.print("Enter the amount for withdraw: $");
        Double withdrawAmount = sc.nextDouble();

        try {
            acc.withdraw(withdrawAmount);
            System.out.println("New balance: $" + acc.getBalance());
        } catch (
                DomainException e) { // Criando uma variável para o objeto de erro encontrado; "e" é só o nome da variável
            System.out.println(e.getMessage());
        }


        sc.close();
    }
}
