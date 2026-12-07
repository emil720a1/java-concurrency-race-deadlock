package counter;

public class PaymentCounter {
    private int count;

    public void addPaymentUnsafe() {
        count++;
    }

    public synchronized void addPayment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
