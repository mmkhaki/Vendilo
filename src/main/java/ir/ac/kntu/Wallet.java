package ir.ac.kntu;

public class Wallet {
    private int balance;
    // private List<Transaction> transaction;
    private User user;

    public Wallet(User user) {
        this.user = user;
        this.balance = user.getBalancewallet();
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
        user.setBalancewallet(balance);
    }

    // public List<Transaction> getTransaction() {
    // return transaction;
    // }

    // public void setTransaction(List<Transaction> transaction) {
    // this.transaction = transaction;
    // }

    public void charge(int price) {
        balance += price;
        user.setBalancewallet(balance);
        // setBalance(balance);
    }

    public void showbalance() {
        System.out.println("Your Balance is: " + user.getBalancewallet());
    }
}
