import java.util.Scanner;

public class operator_ternary {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Pt.Abcdfg");
        System.out.println("===================");
        System.out.println("Apakah nilai akademik anda lebih dari 85 ? ");
        String a = input.next();
        System.out.println("Apakah skill yang anda miliki sudah sesuai dengan loker pekerjaan yang dipilih ?");
        String b = input.next();
        System.out.println("Menurut anda aetelah lolos, apakah akan dapat cepat beradaptasi dengan lingkungan pekerjaannya ? ");
        String c = input.next();
        System.out.println("Apakah siap jika terdapat lembur kerja ?");
        String d = input.next();

        String hasil;

        hasil = a.equals("ya") && b.equals("ya") && c.equals("ya") && d.equals("ya") ? "Selamat anda lolos " : "semangat";
        System.out.println(hasil);
        hasil = a.equals("tidak") && b.equals("tidak") && c.equals("tidak") && d.equals("tidak") ? "Maaaf, anda tidak lolos" : "semangat";
        System.out.println(hasil);
    }
}
