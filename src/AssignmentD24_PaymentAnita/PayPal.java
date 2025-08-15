// ===== 2. IMPLEMENTASI METODE PEMBAYARAN YANG ADA (ENCAPSULATION & POLYMORPHISM) =====

package AssignmentD24_PaymentAnita;

// A. Modifikasi kelas CreditCard dan PayPal untuk mengimplementasikan metode getPaymentDetails() yang baru.
public class PayPal implements Payable {

    // B. Pastikan private fields (seperti cardNumber atau email) dienkapsulasi dengan benar melalui public getters dan setters.
    // Private field -- disembunyikan (ENCAPSULATION)
    private String email;

    // Constructor menerima nomor kartu dari input user/UI lalu menyimpannya ke field (SAVED)
    public PayPal(String email) {
        this.email = email;
    }

    // Getter for email (baca/get email), kemudian nilainya dikembalikan
    public String getEmail() {
        return email;
    }

    // Setter for email (baca/get email)
    public void setEmail(String email) {
        this.email = email;
    }

   // C. Metode pay(double amount) harus tetap mensimulasikan transaksi pembayaran.
    // Metode getPaymentDetails harus mengembalikan string yang merangkum metode pembayaran
    // (contoh:"Credit Card ending in XXXX", "PayPal account: example@email.com", atau "Bank Transferto Account: XXXXX").

    @Override // Menandakan kita menimpa (override) method dari interface/parent 'Payable'
    public String getPaymentDetails () { // pakai method detail metode pembayaran dari interface Payable
        return "Paypal email account " + email; // mengembalikan dengan kalimat lengkap yang akan ditampilkan ke user
    }

    // Simulasi proses pembayaran untuk PayPal
    @Override
    public void pay(double amount) { // pakai method proses pembayaran sebesar amount dari interface Payable
        System.out.println("Paying Rp " + (int) amount + " via " + getPaymentDetails());
    }
}
