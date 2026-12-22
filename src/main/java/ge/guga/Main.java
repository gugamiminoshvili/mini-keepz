package ge.guga;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        // 1. მონეცემები
        String merchant = "Demo Merchant";
        int amountTetri = 10000;
        String status = "PENDING";
        int commission = 2;
        int commissionTetri = 0;
        int netTetri = 0;
        if (status.equals("SUCCESS")) {
            commissionTetri = amountTetri * commission / 100;
            netTetri = amountTetri - commissionTetri;
        } else if (status.equals("PENDING")) {
            IO.println("Waiting for confirmation");
            return;
        } else {
            IO.println("Payment failed - no settlement");
            return;
        }

        IO.println("Merchant: " + merchant);
        IO.println("Amount: " + amountTetri + " Tetri");
        IO.println("Status: " + status);
        IO.println("Commission: " + commissionTetri + " Tetri");
        IO.println("Net to merchant: " + netTetri + " Tetri");

    }
}
