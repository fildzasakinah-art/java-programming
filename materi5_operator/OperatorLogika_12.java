package materi5_operator;

import java.util.Scanner;

public class OperatorLogika_12 {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);

         System.out.print("Inputkan tinggi badan calon pegawai: ");
         int tinggi = input.nextInt();
         System.out.print("Inputkan nilai UN calon pegawai: ");
         int nilaiUN = input.nextInt();

         boolean hasilseleksi = (tinggi >= 160) && (nilaiUN >= 80);
         System.out.print("Hasil seleksi pegawai: " + hasilseleksi);
    }
}
