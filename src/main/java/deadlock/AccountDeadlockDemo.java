package deadlock;

public class AccountDeadlockDemo {
    public static void main(String[] args) throws InterruptedException {
        boolean safeMode = args.length > 0 && args[0].equalsIgnoreCase("safe");
        Account accountA = new Account(1, 1_000);
        Account accountB = new Account(2, 1_000);

        Runnable transferAtoB = () -> transfer(accountA, accountB, safeMode);
        Runnable transferBtoA = () -> transfer(accountB, accountA, safeMode);

        Thread first = new Thread(transferAtoB, "transfer-A-to-B");
        Thread second = new Thread(transferBtoA, "transfer-B-to-A");
        first.start();
        second.start();

        first.join();
        second.join();

        System.out.println("Transfers completed. A=" + accountA.getBalance()
                + ", B=" + accountB.getBalance());
    }

    private static void transfer(Account source, Account target, boolean safeMode) {
        try {
            if (safeMode) {
                source.transferToSafely(target);
            } else {
                source.transferTo(target);
            }
            System.out.println(Thread.currentThread().getName() + " completed");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println(Thread.currentThread().getName() + " was interrupted");
        }
    }
}
