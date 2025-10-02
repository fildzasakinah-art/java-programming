import java.util.Scanner;

public class tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
    
        System.out.println("Pt.Abcdfg");
        System.out.println("===================");
        System.out.println("Nilai akademik diatas 85 ? ");
        String a = input.nextLine();
        System.out.println("Apakah siap jika terdapat lembur kerja ?");
        String b = input.next();

        String hasil;
     
        if (a != "ya" && b != "ya") {
            System.out.println("Selamat anda lolos");
        } else { 
            System.out.println("Maaf anda tdak lolos");
        }
    }
}
