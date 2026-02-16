public class Bil {
    private String märke;
    private String modell;
    private String registreringsnummer;
    private int årsmodell;
    private int hastighet = 0;

    public Bil(String märke, String modell, String registreringsnummer, int årsmodell) {
        if (märke == null || märke.isEmpty()) {
            throw new IllegalArgumentException("Märke får inte vara tomt.");
        }
        if (modell == null || modell.isEmpty()) {
            throw new IllegalArgumentException("Modell får inte vara tomt.");
        }
        if (registreringsnummer == null || registreringsnummer.isEmpty()) {
            throw new IllegalArgumentException("Registreringsnummer får inte vara tomt.");
        }
        if (årsmodell < 1860 || årsmodell > 2026) {
            throw new IllegalArgumentException("Årsmodell måste vara mellan 1860 och 2026.");
        }
        
        
        this.märke = märke;
        this.modell = modell;
        this.registreringsnummer = registreringsnummer;
        this.årsmodell = årsmodell;
        this.hastighet = hastighet;
    }

    public String getMärke() {
        return märke;
    }

    public String getModell() {
        return modell;
    }

    public String getRegistreringsnummer() {
        return registreringsnummer;
    }

    public int getÅrsmodell() {
        return årsmodell;
    }

    public int getHastighet() {
        return hastighet;
    }

    public void setModell(String modell) {
        if (modell == null || modell.isEmpty()) {
            throw new IllegalArgumentException("Modell får inte vara tomt.");
        }
        this.modell = modell;
    }

    //Metod för att öka hastigheten (int ökning)
    public void ökaHastighet(int ökning) {
        if (ökning < 0) {
            throw new IllegalArgumentException("Ökning måste vara ett positivt tal.");
        }
        hastighet += ökning;
    }

    //Metod för att bromsa (int minskning)
    public void bromsa(int minskning) {
        if (minskning < 0) {
            throw new IllegalArgumentException("Minskning måste vara ett positivt tal.");
        }
        hastighet -= minskning;
    }

    //Metod för toString
    @Override
    public String toString() {
        return "Bil{" +
                "märke= " + märke +
                ", modell= " + modell +
                ", registreringsnummer= " + registreringsnummer +
                ", årsmodell= " + årsmodell +
                ", hastighet= " + hastighet +
                '}';
    }

}
