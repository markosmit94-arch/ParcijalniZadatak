public class Vozilo {

    private String regBroj;
    private String marka;
    private int godProiz;

    public Vozilo(String regBroj, String marka, int godProiz) throws NeispravniPodaciException {
        this.regBroj = regBroj;
        this.marka = marka;
        this.godProiz = godProiz;

        if(godProiz <1886){
            throw new NeispravniPodaciException("Neispravan unos");
        }
    }

    public String getRegBroj() throws NeispravniPodaciException {
        return regBroj;
    }

    public void setRegBroj(String regBroj) {
        this.regBroj = regBroj;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public int getGodProiz() throws NeispravniPodaciException {
        return godProiz;
    }

    public void setGodProiz(int godProiz) {
        this.godProiz = godProiz;
    }

    public String prikaziPodatke() {
        return "Registracijski broj vozila: " + getRegBroj() + "\nMarka: " + getMarka() + "\nGodina proizvodnje: " + getGodProiz();
    }
}
