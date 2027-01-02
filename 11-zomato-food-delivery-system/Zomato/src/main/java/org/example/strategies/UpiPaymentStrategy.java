
package org.example.strategies;

public class UpiPaymentStrategy implements PaymentStrategy {

    private String mob;

    public UpiPaymentStrategy(String mob) {
        this.mob = mob;
    }

    @Override
    public boolean pay(double amount) {

        System.out.println(
                "Paid: ₹" + amount
                        + " | Using UPI: " + mob
        );

        return true;
    }
}
