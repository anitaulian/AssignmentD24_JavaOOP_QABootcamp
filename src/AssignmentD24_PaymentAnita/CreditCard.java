// ===== 2. IMPLEMENTASI METODE PEMBAYARAN YANG ADA (ENCAPSULATION & POLYMORPHISM) =====

package AssignmentD24_PaymentAnita;

// A. Modifikasi kelas CreditCard dan PayPal untuk mengimplementasikan metode getPaymentDetails() yang baru.
public class CreditCard implements Payable {

    // B. Pastikan private fields (seperti cardNumber atau email) dienkapsulasi dengan benar melalui public getters dan setters.
    // Private field -- disembunyikan (ENCAPSULATION)
    private String cardNumber;

    // Constructor menerima nomor kartu dari input user/UI lalu menyimpannya ke field (SAVED)
    public CreditCard(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    // Getter for cardNumber (baca/get nomor kartu), kemudian nilainya dikembalikan
    public String getCardNumber() {
        return this.cardNumber;
    }

    //Setter for cardNumber (update/set nomor kartu)
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    // C. Metode pay(double amount) harus tetap mensimulasikan transaksi pembayaran.
    // Metode getPaymentDetails harus mengembalikan string yang merangkum metode pembayaran
    // (contoh:"Credit Card ending in XXXX", "PayPal account: example@email.com", atau "Bank Transferto Account: XXXXX").

    @Override // Menandakan kita menimpa (override) method dari interface/parent 'Payable'
    public String getPaymentDetails() { // pakai method detail metode pembayaran dari interface Payable
        String last4Digits = "XXXX"; // (default) -- penampung 4 digit terakhir

        // cek cardNumber (min. 13 digit)
        if (cardNumber != null && cardNumber.length() >= 13) {
            // ambil 4 digit terakhir dari cardNumber
            last4Digits = cardNumber.substring(cardNumber.length() - 4);
        }

        // mengembalikan dengan kalimat lengkap yang akan ditampilkan ke user
        return "credit card ending in " + last4Digits;
    }

    // Simulasi proses pembayaran untuk Credit Card
    @Override
    public void pay(double amount) { // pakai method proses pembayaran sebesar amount dari interface Payable
        System.out.println("Paying Rp " + (int) amount + " via " + getPaymentDetails());
    }
}