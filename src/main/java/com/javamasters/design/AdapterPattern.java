package com.javamasters.design;

/**
 * Lesson 157: Adapter Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/adapter-pattern
 */
public class AdapterPattern {
    public static void main(String[] args) {
        interface PaymentGateway { boolean charge(int cents); }
        class LegacyBankApi { int debit(int cents) { return cents > 0 ? 0 : -1; } }
        class BankAdapter implements PaymentGateway {
            private final LegacyBankApi bank;
            BankAdapter(LegacyBankApi bank) { this.bank = bank; }
            public boolean charge(int cents) { return bank.debit(cents) == 0; }
        }
        System.out.println(new BankAdapter(new LegacyBankApi()).charge(2500));
    }
}
