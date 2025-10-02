package materi5_operator;

import java.util.Scanner;

public class OperatorLogika5 {
     static void main(String[] args){
         Scanner input = new Scanner(System.in);

        System.out.println("Berikut ini manakah yang termasuk jenis operator di dalam pemograman Java? ");
        System.out.println("A. Operator Indosat");
        System.out.println("B. Operator Aritmatika");
        System.out.println("C. Operator Telkomsel");
        System.out.println("D. Operator Assigment");

        char jawaban = (input.next()).charAt(0);

        boolean cekjawaban = (jawaban == 'B') || (jawaban == 'D');
        System.out.println("Hasil jawaban: " + cekjawaban);
     }
}


   
       
  