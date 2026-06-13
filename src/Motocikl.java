public class Motocikl extends Vozilo {

    private String tipMotora;

    public Motocikl(String regBroj, String marka, int godProiz, String tipMotora) {
        super(regBroj, marka, godProiz);
        this.tipMotora = tipMotora;
    }

    public String getTipMotora() {
        return tipMotora;
    }

    public void setTipMotora(String tipMotora) {
        this.tipMotora = tipMotora;
    }

    @Override
    public String prikaziPodatke() {
        return super.prikaziPodatke() + "\nTip motora: " + getTipMotora() + "\n";
    }
}
