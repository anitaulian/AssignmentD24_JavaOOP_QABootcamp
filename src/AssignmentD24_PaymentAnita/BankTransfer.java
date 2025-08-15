// ===== 3. MENAMBAHKAN METODE PEMBAYARAN BARU (INHERITANCE, ENCAPSULATION & POLYMORPHYSM) =====

package AssignmentD24_PaymentAnita;

// D. Buat kelas konkret BankTransfer yang extends OnlinePayment dan
// mengimplementasikan interface Payable (melalui OnlinePayment).
public class BankTransfer extends OnlinePayment {

    // E. BankTransfer harus memiliki private fields tambahan seperti :
    //    bankName dan accountNumber, yang dienkapsulasi dengan benar.
    private String bankName;
    private String accountNumber;

    // Constructor menerima bankName & accountNumber dari input user/UI lalu menyimpannya ke field (SAVED)
    public BankTransfer (String bankName, String accountNumber) {
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }

    // Getter for bankName (get/baca bankName), kemudian nilainya dikembalikan
    public String getBankName() {
        return bankName;
    }

    // Setter for bankName (set/update bankName)
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    // Getter for accountNumber (get/baca accountNumber), kemudian nilainya dikembalikan
    public String getAccountNumber() {
        return accountNumber;
    }

    // Setter for accountNumber (set/update accountNumber)
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    // F. Implementasikan metode pay(double amount) pada BankTransfer untuk mensimulasikan pembayaran transfer bank.
    @Override
    public void pay(double amount) {
        System.out.println("Paying Rp " + (int) amount + " via " + getPaymentDetails());
    }

    // G. Implementasikan metode getPaymentDetails() untuk BankTransfer, yang menampilkan detail khusus transfer bank.
    @Override
    public String getPaymentDetails() {
        return "Bank " + bankName + " Nomor Rekening " + accountNumber;
    }
}
