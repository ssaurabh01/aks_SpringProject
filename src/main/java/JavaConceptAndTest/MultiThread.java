package JavaConceptAndTest;

import java.util.Scanner;

class Account {
    int balance;

    Account(int balance) {
        this.balance = balance;
    }

    // check balance
    boolean isSufficient(int withdrawAmount) {
        return balance >= withdrawAmount;
    }

    // withdraw money (synchronized to prevent race condition)
    void withdraw(int amount, String name){
        balance = balance - amount;
        System.out.println(name + " Transaction Successful. ");
        System.out.println(name + " Current Balance is " + balance);
    }

}

class Customer implements Runnable {
    Account account;
    String name;

    Customer(Account acc, String name) {
        this.account = acc;
        this.name = name;
    }

    @Override
    public void run() {
        // Example: each customer tries to withdraw 700
        Scanner sc = new Scanner(System.in);
        synchronized (account){
            System.out.println("Enter the amount to withdraw for " + name + ":");
            int amount = sc.nextInt();
            if(account.isSufficient(amount)){
                account.withdraw(amount,name);
            }else{
                System.out.println("Gareeb hai aap");
            }
            
        }
    }
}


public class MultiThread {
    public static void main(String[] args) {
        Account a1 = new Account(5000);
        Customer c1 = new Customer(a1, "Saurabh");
        Customer c2 = new Customer(a1, "Suman");
        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);
        t1.start();
        t2.start();
    }
}
