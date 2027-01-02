
package org.example.strategies;

public class CardPayment implements PaymentStrategy {

    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {

        System.out.println(
                "Paid: ₹" + amount
                        + " | Using Card: " + cardNumber
        );

        return true;
    }
}
