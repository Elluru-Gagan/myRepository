class Account {
    String name;
    String account_type;
    int acc_number;
    double balance;
    
    Account(String a, String b, int c, double d) {
        name = a;
        account_type = b;
        acc_number = c;
        balance = d;
    }
    void deposite(double amount) {
        balance = balance + amount;
        System.out.println("Current Balance is = " + balance);
    }
    void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("After Withdraw, Current Balance is = " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
    void display() {
        System.out.println("Name = " + name);
        System.out.println("Account Type = " + account_type);
        System.out.println("Account Number = " + acc_number);
        System.out.println("Balance = " + balance);
        System.out.println("------------------------");
    }
}
public class Banking {
    public static void main(String[] args) {
        Account ac1 = new Account("Raj", "Saving", 12223, 1000);
        System.out.println("Account 1 Details:");
        ac1.deposite(1000);
        ac1.display();
        ac1.withdraw(500);
        
        System.out.println("\nAccount 2 Details:");
        Account ac2 = new Account("viRaj", "Saving", 1900, 2500);
        ac2.deposite(1000);
        ac2.display();
        ac2.withdraw(500);
    }
}