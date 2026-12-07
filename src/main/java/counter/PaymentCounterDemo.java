package counter;

import java.util.ArrayList;
import java.util.List;


public class PaymentCounterDemo {
    public static void main(String[] args) throws InterruptedException {
        boolean synchronizedMode = args.length == 0 || args[0].equalsIgnoreCase("safe");
        PaymentCounter counter = new PaymentCounter();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            Thread thread = new Thread(() -> {
                for (int j = 0; j < 40_000; j++) {
                    if (synchronizedMode) {
                        counter.addPayment();
                    } else {
                        counter.addPaymentUnsafe();
                    }
                }
            });

            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Фактично: " + counter.getCount());
        System.out.println("Очікувалось: 480000");
        System.out.println("Режим: " + (synchronizedMode ? "synchronized" : "без синхронізації"));
    }
}
