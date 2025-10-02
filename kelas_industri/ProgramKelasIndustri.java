import javax.swing.JOptionPane;

public class ProgramKelasIndustri {
    public static void main(String[] args) {

          String nilaisiswa= JOptionPane.showInputDialog("Masukkan nilai rapot: ");
          int nilai = Integer.parseInt(nilaisiswa);

          String umursiswa = JOptionPane.showInputDialog("Masukkan umur siswa: ");
          int umur = Integer.parseInt(umursiswa);

          boolean lulusNilai = (nilai >= 78) && (umur >= 15);

            JOptionPane.showMessageDialog(null, "Hasil seleksi siswa: " + lulusNilai);
    }
}     