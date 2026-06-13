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

    public void spremiPodatkeUDatoteku(String datoteka) throws IOException {

        try(PrintWriter writer = new PrintWriter(new FileWriter(datoteka))){

            for(Vozilo vozilo : evidencija){
                if(vozilo instanceof Automobil){
                    writer.println("Automobil");
                }
                else if(vozilo instanceof Motocikl){
                    writer.println("Motocikl");
                }

                writer.println(vozilo.getRegBroj());
                writer.println(vozilo.getMarka());
                writer.println(vozilo.getGodProiz());

                if(vozilo instanceof Automobil){
                    writer.println(((Automobil)vozilo).getBrojVrata());
                }
                else if(vozilo instanceof Motocikl){
                    writer.println(((Motocikl)vozilo).getTipMotora());
                }
            }
        }
    }

    public void ucitajPodatkeIzDatoteke(String datoteka) throws IOException {

        try(BufferedReader reader = new BufferedReader(new FileReader(datoteka))){
            String red;

            while((red = reader.readLine()) != null){

                String tipVozila = red.trim();
                String registracijskiBroj=reader.readLine().trim();
                String marka=reader.readLine().trim();
                int godinaProizvodnje=Integer.parseInt(reader.readLine().trim());

                switch(tipVozila){
                    case "Automobil":
                        int brojVrata=Integer.parseInt(reader.readLine().trim());
                        Automobil automobil=new Automobil(registracijskiBroj, marka, godinaProizvodnje, brojVrata);
                        break;
                    case "Motocikl":
                        String tipMotora=reader.readLine().trim();
                        Motocikl motocikl=new Motocikl(registracijskiBroj, marka, godinaProizvodnje, tipMotora);
                        break;
                    default:
                        throw new NeispravniPodaciException("Nepoznat tip vozila: " + tipVozila);
                }
            }
        }
    }
}
