import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {

        EvidencijaVozila evidencija = new EvidencijaVozila();
        boolean izbor=true;
        FileWriter fw=new FileWriter("vozilo.txt");

        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){

            while(izbor){

                System.out.println("Koje vozilo unosite?");
                System.out.println("1. Automobil");
                System.out.println("2. Motocikl");
                System.out.println("Prekid za izlaz");
                String opcija =  br.readLine();

                if(opcija.equals("1") || opcija.equals("Automobil")){
                    System.out.println("Unesite podatke o automobilu: ");
                    System.out.print("Registracijski broj: ");
                    int regBroj = Integer.parseInt(br.readLine());
                    System.out.print("Marka: ");
                    String marka = br.readLine();
                    System.out.print("Godina proizvodnje: ");
                    int godProiz=Integer.parseInt(br.readLine());
                    System.out.print("Broj vrata: ");
                    int brojVrata = Integer.parseInt(br.readLine());

                    Automobil automobil=new Automobil(regBroj, marka, godProiz, brojVrata);
                    evidencija.getEvidencija().add(automobil);
                }

                else if(opcija.equals("2") || opcija.equals("Motocikl")){
                    System.out.println("Unesite podatke o motociklu: ");
                    System.out.print("Registracijski broj: ");
                    int regBroj2 = Integer.parseInt(br.readLine());
                    System.out.print("Marka: ");
                    String marka2 = br.readLine();
                    System.out.print("Godina proizvodnje: ");
                    int godProiz2=Integer.parseInt(br.readLine());
                    System.out.print("Tip motora: ");
                    String tipMotora = br.readLine();

                    Motocikl motocikl=new Motocikl(regBroj2, marka2, godProiz2, tipMotora);
                    evidencija.getEvidencija().add(motocikl);
                }

                else if(opcija.equals("x") || opcija.equals("prekid")){
                    break;
                }

                else throw new RuntimeException("Neispravan unos");
            }
        }

        catch (Exception e) {
            throw new RuntimeException(e);
        }

        for (Vozilo vozilo : evidencija.getEvidencija()) {
            fw.write(vozilo.prikaziPodatke());
        }
        fw.close();

        evidencija.ucitajPodatkeIzDatoteke();
    }
}
