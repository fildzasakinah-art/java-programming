package materi9_array;
import javax.swing.JOptionPane;

public class tugas2 {
    public static void main(String[] args) {
        String namaSiswa[] = new String[5];
        //untuk mengulang sebanyak String[?]

       //looping inputan user dan menyimpan ke array
        for (int i = 0; i < namaSiswa.length; i++) {
            namaSiswa[i] = JOptionPane.showInputDialog("Masukkkan nama teman Anda");
        }
    
    //menampilkan isi array
    for (int i = 0; i < namaSiswa.length; i++) {
        System.out.println((i+1) + ". " + namaSiswa[i]);
        //menampilkan output JOptionPane
    }
}
}