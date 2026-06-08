public class NeispravniPodaciException extends Exception {

    private String Vozilo;

    public NeispravniPodaciException() {
        super();
    }

    public NeispravniPodaciException(String message, String vozilo) {
        super(message);
        this.Vozilo = vozilo;
    }

    public String getVozilo() {
        return Vozilo;
    }

    public void setVozilo(String vozilo) {
        Vozilo = vozilo;
    }
}
