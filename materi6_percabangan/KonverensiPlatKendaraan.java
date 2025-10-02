package materi6_percabangan;
import javax.swing.JOptionPane;
//untuk memanggil kelas JOptionPane dari paket javax.swing

public class KonverensiPlatKendaraan {
    public static void main(String[] args) {
        //membuat input dialog untuk mengambil input dari user
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor kedaraan: ");
        //umtuk memasukkan input kode plat nomor kendaraan dari user

        switch (platnomor) {
            //percabangan switch untuk mengecek nilai dari variabel platnomor
            case "p":
            //jika nilai platnomor adalah "p" maka akan mengeksekusi perintah yang ada di system.out.println
            System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo");
            break;
            case "N":
            System.out.println("Lumajang, Probolinggo, Pasuruan, Malang");
            break;
            case "L":
            System.out.println("Surabaya");
            break;
            //break berfungsi untuk menghentikan eksekusi setelah menemukan kecocokan pada salah satu case
            default:
            //default berfungsi untuk menangani kasus dimana nilai platnomor tidak sesuai dengan case yang ada
            //jika nilai platnomor tidak sesuai dengan case yang ada maka akan mengeksekusi perintah yang ada di system.out.println
            System.out.println ("Yang Anda inputkan tidak tersedia dalam data kami");
        }
    }
    
}
