package practice_2;

public class BankAccount {

    String owner;
    double balance;

    public BankAccount(String someOwner, double someBalance){
        owner = someOwner;
        balance = someBalance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double deposit(double amount){
        if (amount <= 0) {
            System.out.println("Депозит не может ровняться 0");
        }
        return balance = balance + amount;
    }

    public double withdraw(double amount){
        if (amount > balance) {
            System.out.println("Недостаточно средств");
            return balance;
        }




        if (amount <= 0) {
            System.out.println("Сумма вывода должна быть больше 0");
        }
        return balance = balance - amount;
    }
    public void printBalance(){
        System.out.println("Баланс счета: " + getBalance());
    }
}
