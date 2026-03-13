import java.util.Scanner;

class ATM {
    private double balance;

    ATM(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("amount:deposited:" + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal amount: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void checkBalance() {
        System.out.println("Current balance: " + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM user = new ATM(1000);
        int choice;
        while (true) {
            System.out.println("--------------");
            System.out.println("1.DEPOSIT");
            System.out.println("2.WITHDRAW");
            System.out.println("3.CHECK BALANCE");
            System.out.println("4.EXIT");
            System.out.println("enter ur choice");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("enter deposit amount");
                    double depositAmount = sc.nextDouble();
                    user.deposit(depositAmount);
                    break;
                case 2:
                    System.out.println("enter withdraw amount");
                    double withdrawAmount = sc.nextDouble();
                    user.withdraw(withdrawAmount);
                    break;
                case 3:
                    user.checkBalance();
                    break;
                case 4:
                    System.out.println("thankyou for using atm");
                    return;
                default:
                    System.out.println("invalid choice");
            }
        }

    }
}
