package materi3_4;
import java.util.Scanner;

public class tugas_6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Inputkan nama lengkap: ");
        String nama = input.nextLine();

        System.out.println("Inputkan usia:");
        int usia = input.nextInt();

        System.out.println("Inputkan kota asal: ");
        String kotaasal = input.next();

        System.out.println("Inputkan tinggi: ");
        double tinggi = input.nextDouble();

        System.out.println("\n======= Output =======");
        System.out.println("Nama Lengkap : " + nama);
        System.out.println("Usia: " + usia);
        System.out.println("Kota Asal: " + kotaasal);
        System.out.println("Tinggi Badan: " + tinggi);
    }
}