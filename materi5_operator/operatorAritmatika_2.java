package materi5_operator;
import java.io.*;
// java.io adalah paketnya dan BufferedReader adalah kelasnya.

public class operatorAritmatika_2 {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader berfungsi sebagai pembaca karakter, array atupun baris.
        // IOException adalah jenis pengecualian yang terjadi ketika terjadi masalah dalam operasi input/output (I/O), 
        //seperti membaca atau menulis file, atau berinteraksi dengan jaringan. 

        System.out.println("Inputkan nilai a: ");
        int a = Integer.parseInt(input.readLine());
        //int = berfungsi sebagai pembaca baris input, yang akan dikonverensi ke bilangan bulat,
        //dan akan disimpan di 1 variable yang tertulis. 
        //integer (bilangan bulat).
        //redLine = berfungsi sebagai pembaca baris input.

        System.out.println("Inputkan nilai b: ");
        int b = Integer.parseInt(input.readLine());
        //---,,----

        System.out.println("Inputkan nilai c: ");
        int c = Integer.parseInt(input.readLine());
        //----,,,----

        int hasil = a + b * c;
        System.out.println("\nMaka Hasil Perhitungan = " + hasil);
        //menghitung hasil dari variabel.
        //dan menampilkan output hasil.
    }
    
}
