package ge.guga;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        // მონეცემები
        String merchant = "Demo Merchant";
        String status = "SUCCESS";
        int amountTetri = 10000;
        int commissionPercent = 2;
        int commissionTetri;
        int netTetri;

        // გამოთვლა
        if (status.equals("SUCCESS")) {
            commissionTetri = calculateCommission(amountTetri, commissionPercent);
            netTetri = calculateNet(amountTetri, commissionTetri);

        } else if (status.equals("PENDING")) {
            IO.println("Waiting for confirmation");
            return;
        } else {
            IO.println("Payment failed - no settlement");
            return;
        }

        printReceipt(merchant, amountTetri, status, commissionTetri, netTetri);

    }

    static int calculateCommission(int amountTetri, int commissionPercent) {
        return amountTetri * commissionPercent / 100;
    }

    static int calculateNet(int amountTetri, int commissionTetri) {
        return amountTetri - commissionTetri;
    }

    static void printReceipt(String merchant, int amountTetri, String status, int commissionTetri, int netTetri ) {
        IO.println("Merchant: " + merchant);
        IO.println("Amount: " + amountTetri + " Tetri");
        IO.println("Status: " + status);
        IO.println("Commission: " + commissionTetri + " Tetri");
        IO.println("Net to merchant: " + netTetri + " Tetri");
    }
}
