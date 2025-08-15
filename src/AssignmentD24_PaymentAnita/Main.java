package AssignmentD24_PaymentAnita;

import java.util.ArrayList;
import java.util.Scanner;

// A. Pada metode main (atau kelas terpisah PaymentProcessor), buat instances (objek) dari CreditCard, PayPal, dan BankTransfer.
public class Main {
    public static void main(String[] args) {
        // ========== ARRAYLIST (tanpa Scanner) ==========
        System.out.println("=== Berikut output yang ditampilkan jika menggunakan ARRAYLIST (tanpa scanner) ==="); // cuma header penjelasan aja untuk mentor

        // Satu tipe (Payable) menampung banyak objek berbeda (POLYMORPHYSM)
        Payable creditCardPayment = new CreditCard("4123456789101");
        Payable payPalPayment = new PayPal("dummyanit@gmail.com");
        Payable bankTransferPayment = new BankTransfer("JAGO ", "555511113333");

        // B. Buat ArrayList(atau koleksi sejenis) yang dapat menampung objek bertipe Payable.
        ArrayList<Payable> paymentMethods = new ArrayList<>(); //nama koleksi : paymentMethods --- (POLYMORPHYSM)

        // C. Tambahkan objek CreditCard, PayPal, dan BankTransfer ke dalam ArrayList. -- (POLYMORPHYSM)
        paymentMethods.add(creditCardPayment);
        paymentMethods.add(payPalPayment);
        paymentMethods.add(bankTransferPayment);

        // D. Lakukan perulangan pada koleksi tersebut. Untuk setiap objek Payable:
        // 1. Panggil metode getPaymentDetails() dan cetak hasilnya.
        // 2. Panggil metode pay()
        // E. Tunjukkan Polymorphism dengan memperlihatkan bagaimana objek yang berbeda
        //    merespons pemanggilan metode yang sama (pay dan getPaymentDetails) dengan cara yang unik.
        for (int i = 0; i < paymentMethods.size(); i++) { // loop dari i = 0 sampai indeks terakhir (size - 1) di daftar paymentMethods
            Payable metode = paymentMethods.get(i); // mengambil objek bertipe Payable pada posisi ke-i (bisa CreditCard, PayPal, BankTransfer) -- (POLYMORPHYSM)
            double amountToPay = 5000 * (i + 1); // membuat nominal amount yang berbeda untuk setiap objek
            metode.pay(amountToPay); // pembayaran dijalankan -- (POLYMORPHYSM)
        }

        System.out.println();

        // ========== BONUS (OPTIONAL) ==========
        // *Komentar membantu menjelaskan fungsi kode.
        // *Menggunakan Scanner untuk input nilai atau pilihan dari user (misal: memilih metode pembayaran).
        System.out.println("=== [BONUS-Optional] Berikut output yang ditampilkan jika menggunakan SCANNER ==="); // cuma header penjelasan aja untuk mentor

        Scanner in = new Scanner(System.in); // untuk baca inputan dari keyboard (user)
        Payable selectedMethod; // menampung pilihan user dalam memilih metode pembayaran yang digunakan

        // loop pilihan: akan terus mengulang sampai user mengisi pilihan yang valid (1/2/3)
        while (true) {
                System.out.println("PILIH METODE PEMBAYARAN (1/2/3): ");
                System.out.println("1. Credit Card");
                System.out.println("2. PayPal");
                System.out.println("3. Bank Transfer");
                System.out.println("Masukkan pilihanmu : ");

                String pilihan = in.nextLine().trim(); // baca pilihan user (hapus spasi di kiri/kanan)

                if (pilihan.equals("1")) { // jika user memilih Credit Card
                    System.out.println("Masukkan Card Number (minimal 13 digit): "); // minta user input no. kartu
                    String cardNumber = in.nextLine().trim(); // baca nomor kartu lalu di trim (buang spasi awal-akhir)
                    cardNumber = cardNumber.replaceAll("\\D", ""); // dari semua yang dinput user akan menyisakan digit angka saja (selain angka dihapus)
                    while (cardNumber.length() < 13) { // validasi apakah inputan sesuai minimal 13 digit
                        System.out.print("Card Number terlalu pendek/Input harus berupa angka. \nMasukkan Card Number (minimal 13 digit): "); // kalau tidak minta input ulang
                        cardNumber = in.nextLine().trim().replaceAll("\\D", ""); // dari semua yang dinput user akan menyisakan digit angka saja (selain angka dihapus)
                    }
                    selectedMethod = new CreditCard(cardNumber); // objek CreditCard dari cardNumber yang valid dibikin, lalu disimpan ke variabel selectedMethod
                    break; // keluar dari loop jika sudah sesuai/valid

                } else if (pilihan.equals("2")) { // jika user memilih PayPal
                    System.out.println("Masukkan Email PayPal: "); // minta user input email
                    String email = in.nextLine().trim(); // baca nomor kartu lalu di trim (buang spasi awal-akhir)
                    selectedMethod = new PayPal(email); // objek PayPaldari email dibikin, lalu disimpan ke variabel selectedMethod
                    break; // keluar dari loop jika sudah sesuai

                } else if (pilihan.equals("3")) { // jika user memilih BankTransfer
                    System.out.println("Masukkan Nama Bank: "); // minta user input Nama Bank
                    String bankName = in.nextLine().trim(); // baca nomor kartu lalu di trim (buang spasi awal-akhir)
                    System.out.println(("Masukkan No. Rekening: ")); // minta user input No.Rek
                    String accountName = in.nextLine().trim(); // baca nomor kartu lalu di trim (buang spasi awal-akhir)
                    selectedMethod = new BankTransfer(bankName, accountName); // objek BankTransfer dari bankName & accountName dibikin, , lalu disimpan ke variabel selectedMethod
                    break; // keluar dari loop jika sudah sesuai
                }

            System.out.println("Pilihanmu Salah"); // info jika pilihan menu dari user tidak sesuai, akan loop lagi ke menu awal untuk memilih dengan benar
        }
        System.out.print("Masukkan jumlah yang ingin dibayarkan (contoh: 12000, 360000, 1500000 — tanpa titik/koma/spasi, hanya angka): ");
        String amountText = in.nextLine().trim().replaceAll("\\D", ""); // baca input nominal angka sbg String lalu di trim (buang spasi awal-akhir), serta buang yang selain angka
        double amount = Double.parseDouble(amountText); // ubah teks jadi angka double

        // Menjalankan simulasi pembayaran
        selectedMethod.pay(amount);

        // Tutup Scanner
        in.close();
    }
}