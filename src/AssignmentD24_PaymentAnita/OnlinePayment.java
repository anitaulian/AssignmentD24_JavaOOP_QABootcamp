// ===== 3. MENAMBAHKAN METODE PEMBAYARAN BARU (INHERITANCE, ENCAPSULATION & POLYMORPHYSM) =====

package AssignmentD24_PaymentAnita;

// A. Buat kelas abstrak baru bernama OnlinePayment yang mengimplementasikan interface Payable.
// Kelas ini akan menjadi base class untuk metode pembayaran online.
public abstract class OnlinePayment implements Payable {

    // B. OnlinePayment harus memiliki private field umum transactionId dengan getters dan setters yang sesuai.
    // Private field -- disembunyikan (ENCAPSULATION)
    private String transactionId;

    // Getters for transactionID (get/baca ID Transaksi), kemudian nilainya dikembalikan
    public String getTransactionId() {
        return transactionId;
    }

    // Setters for transactionID (set/updae ID Transaksi)
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    // C. Metode getPaymentDetails() di OnlinePayment harus bersifat abstrak sehingga subclass wajib mengimplementasikannya.
    public abstract String getPaymentDetails();
}
