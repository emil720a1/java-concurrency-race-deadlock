package deadlock;

public class Account {
    private final int id;
    private int balance;

    public Account(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public int getBalance() {
        return balance;
    }

    public void transferTo(Account target) throws InterruptedException {
        synchronized (this) {
            Thread.sleep(50);
            synchronized (target) {
                balance -= 100;
                target.balance += 100;
            }
        }
    }

    public void transferToSafely(Account target) throws InterruptedException {
        Account first = this.id < target.id ? this : target;
        Account second = this.id < target.id ? target : this;

        synchronized (first) {
            Thread.sleep(50);
            synchronized (second) {
                this.balance -= 100;
                target.balance += 100;
            }
        }
    }
}
