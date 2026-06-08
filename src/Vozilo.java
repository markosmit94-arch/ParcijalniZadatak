public class Vozilo {

    private int regBroj;
    private String marka;
    private int godProiz;

    public Vozilo(int regBroj, String marka, int godProiz) {
        this.regBroj = regBroj;
        this.marka = marka;
        this.godProiz = godProiz;
    }

    public int getRegBroj() {
        if(regBroj <0){
            throw new IllegalArgumentException("Neispravan unos");
        }
        return regBroj;
    }

    public void setRegBroj(int regBroj) {
        this.regBroj = regBroj;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public int getGodProiz() {
        if(godProiz <0){
            throw new IllegalArgumentException("Neispravan unos");
        }
        return godProiz;
    }

    public void setGodProiz(int godProiz) {
        this.godProiz = godProiz;
    }

    public String prikaziPodatke() {
        return "Registracijski broj vozila: " + getRegBroj() + "\nMarka: " + getMarka() + "\nGodina proizvodnje: " + getGodProiz();
    }
}
