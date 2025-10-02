package materi8_perulanganlanjutan;

public class continue2 {
    public static void main(String[] args) {
        for (int i = 1; 1 <= 20; i++) {
            //Membuat perulangan dengan variabel i mulai dari 1.
            if (i >=6 && i <= 15) {
                //Memeriksa apakah nilai i berada di antara 6 dan 15 (inklusif).
                //Jika benar, maka perintah continue; dijalankan, melewati sisa kode di dalam blok 
                //perulangan untuk iterasi tersebut (angka 6 sampai 15 tidak dicetak).
                continue;
            }
            System.out.print(i + "\t");
        }
    }
}
