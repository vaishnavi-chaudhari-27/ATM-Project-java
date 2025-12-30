import java.util.Scanner;

public class ATM {
    private int pin;
    private int balance;

    Scanner sc = new Scanner(System.in);

    public ATM (int pin, int balance) {
        this.pin = pin;
        this.balance = balance;
    }
    
    public void verifypin() {
        System.out.println("Enter PIN:");
        int userpin = sc.nextInt();
        if (userpin == pin) {
            System.out.println("PIN Verified!");
        } else {
            System.out.println("Invalid PIN!");
            System.exit(0);
        }
    }

    public void menu() {
        while (true) {
      
         System.out.println("\n-----ATM MENU");
                    System.out.println("1 Check Balance");
                    System.out.println("2 Withdraw");
                    System.out.println("3 Deposit");
                    System.out.println("4 Exit");

                    System.out.print("Enter your choice:");

                    int choice = sc.nextInt();

                     switch (choice) {
                        case 1:
                            checkBalance();
                            break;
                        case 2:
                            System.out.print("Enter amount to withdraw: ");
                            int w = sc.nextInt();
                            withdraw(w);
                            break;
                        case 3:
                            System.out.print("Enter amount to deposit: ");
                            int d = sc.nextInt();
                            deposit(d);
                            break;
                        case 4:
                            System.out.println("Thank you for using ATM!");
                            System.exit(0);
                        default:
                            System.out.println("Invalid Choice!");
                     }
        }
    }
    public void checkBalance() {
        System.out.println("Your Balance: " + balance);
    }

    public void withdraw(int amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrae Successful!");
            System.out.println("Remaining Balance: " + balance);
        }
    }

public void deposit (int amount) {
    balance += amount;
    System.out.println("Deposit Successful!");
    System.out.println("Updated Balance: " + balance);
}
}
