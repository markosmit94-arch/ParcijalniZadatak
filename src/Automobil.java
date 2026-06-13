public class Automobil extends Vozilo {

    private int brojVrata;

    public Automobil(String regBroj, String marka, int godProiz, int brojVrata) throws NeispravniPodaciException {
        super(regBroj, marka, godProiz);
        this.brojVrata = brojVrata;

        if(brojVrata < 2){
            throw new NeispravniPodaciException("Neispravan unos");
        }
    }

    public int getBrojVrata() {
        return brojVrata;
    }

    public void setBrojVrata(int brojVrata) {
        this.brojVrata = brojVrata;
    }

    @Override
    public String prikaziPodatke() {
        return super.prikaziPodatke() + "\nBroj vrata: " + getBrojVrata() + "\n";
    }
}
