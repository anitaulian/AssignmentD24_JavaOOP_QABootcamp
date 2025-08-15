// ===== 1. REFACTOR PAYABLE INTERFACE (ABSTRACTION) =====

package AssignmentD24_PaymentAnita;

// A. Tambahkan metode baru String getPaymentDetails() pada interface Payable
// B. Metode ini harus mengembalikan string yang merangkum metode pembayaran
//    (contoh:"Credit Card ending in XXXX","PayPal account: example@email.com", atau "Bank Transferto Account: XXXXX").

public interface Payable { // semua class pembayaran akan mengikuti interface ini
    void pay(double amount); // proses pembayaran sebesar amount
    String getPaymentDetails(); // detail metode pembayaran
}
