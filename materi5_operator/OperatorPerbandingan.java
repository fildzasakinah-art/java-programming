package materi5_operator;

public class OperatorPerbandingan {
    static void main(String[] args){
        boolean hasilperbandingan;
        int a = 10;
        int b = 15;

        System.out.println("Nilai a = " + a + "\nNilai b = " + b + "\n");

        hasilperbandingan = a == b;
        System.out.println("a == b ? " + hasilperbandingan);

        hasilperbandingan = a != b;
        System.out.println("a != b ? " + hasilperbandingan);

        hasilperbandingan = a > b;
        System.out.println("a > b ? " + hasilperbandingan);

        hasilperbandingan = a < b;
        System.out.println("a < b ? " + hasilperbandingan);

        hasilperbandingan = a >= b;
        System.out.println("a >= b ? " + hasilperbandingan);

        hasilperbandingan = a<= b;
        System.out.println("a <= b ? " + hasilperbandingan);

    }
}
