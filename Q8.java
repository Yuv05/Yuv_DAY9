interface Account {
    void displayInterest();
}

class SavingsAccount implements Account {
    public void displayInterest() {
        System.out.println("Savings Interest: 4%");
    }
}

class FixedDeposit implements Account {
    public void displayInterest() {
        System.out.println("Fixed Deposit Interest: 7%");
    }
}

class RecurringDeposit implements Account {
    public void displayInterest() {
        System.out.println("Recurring Deposit Interest: 6%");
    }
}

public class Q8 {
    public static void main(String[] args) {
        Account a = new SavingsAccount();
        a.displayInterest();
    }
}