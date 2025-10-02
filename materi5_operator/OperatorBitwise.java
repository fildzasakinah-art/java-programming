package materi5_operator;

public class OperatorBitwise {
    public static void main(String[] args) {
        int a= 10;
        int b = 12;
        int hasil;

        hasil = a & b;
        System.out.println("Hasil a & b = " + hasil);

        hasil = a | b;
        System.out.println("Hasil a | b = " + hasil);   

        hasil = a ^ b;
        System.out.println("Hasil a ^ b = " + hasil);   

        hasil = ~a;
        System.out.println("Hasil ~a = " + hasil);  

        hasil = a << 1;
        System.out.println("Hasil a << 2 = " + hasil);

        hasil = a >> 1;         
        System.out.println("Hasil a >> 2 = " + hasil);  
        
    }
}
