import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

public class EvidencijaVozila {

    private ArrayList<Vozilo> evidencija;

    public EvidencijaVozila(){
        this.evidencija = new ArrayList<>();
    }

    public ArrayList<Vozilo> getEvidencija() {
        return evidencija;
    }

    public void ucitajPodatkeIzDatoteke() throws IOException {
        FileReader fw=new FileReader("vozilo.txt");
        int c;
        while ((c = fw.read()) != -1) {
            System.out.print((char)c+"");
        }
    }
}
