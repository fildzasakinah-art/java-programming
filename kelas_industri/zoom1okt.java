import javax.swing.JOptionPane;

public class zoom1okt {
    public static void main(String[] args) {
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor kedaraan: ");

        switch (platnomor) {
            
            case "p":
           
            System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo");
            break;
            case "N":
            System.out.println("Lumajang, Probolinggo, Pasuruan, Malang");
            break;
            case "L":
            System.out.println("Surabaya");
        
            break;
            
            default:
           
            System.out.println ("Yang Anda inputkan tidak tersedia dalam data kami");
        }
    }
    
}
