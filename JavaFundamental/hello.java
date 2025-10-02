package JavaFundamental;
// package JavaFundamental merupakan deklarasi nama paket
// atau folder lokasi penyimpanan file javanya
// File hello.java merupakan nama file yang berisi kode program java
// yang disimpan di package JavaFundamental
public class hello {
    // class hello merupakan deklarasi kelas 
    // yang mana nama class harus sama dengan nama file 
    // yaitu hello.java
    public static void main(String[] args) {
        // public adalah akses modifier yang memumungkinkan metode ini diakses dari luar
        // main adalah metode utama yang akan dieksekusi saat program dijalankan
        // args adalah parameter yang dapat digunakan untuk menerima argumen
        // dari command line
        System.out.println("Hello, World!");
        // Syestem.out.println adalah perintah untuk mencetak perintah ke layar 
        // "Hello, World!" adalah teks yang akan dicetak
    }
}