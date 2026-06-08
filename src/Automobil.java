public class Automobil extends Vozilo {

    private int brojVrata;

    public Automobil(int regBroj, String marka, int godProiz, int brojVrata) {
        super(regBroj, marka, godProiz);
        this.brojVrata = brojVrata;
    }

    public int getBrojVrata() {
        if(brojVrata < 0){
            throw new IllegalArgumentException("Neispravan unos");
        }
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
