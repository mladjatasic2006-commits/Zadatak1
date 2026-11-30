package vozilo;
import vozilo.izuzeci.VoziloException;
import vozilo.kategorija.KategorijaVozilo;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Vozilo {
    private String registracija;
    private String vlasnik;
    private LocalDateTime datumRegistracije;
    protected double predjenaKilometraza;
    private boolean uSaobracaju;
    private KategorijaVozilo kategorija;

    public String getRegistracija() {
        return registracija;
    }

    public void setRegistracija(String registracija) throws VoziloException {
       if(registracija==null||registracija.isEmpty()||(registracija.charAt(2)!='-'&&registracija.charAt(6)!='-')){
           throw new VoziloException("Greska");
       }
        this.registracija = registracija;
    }

    public KategorijaVozilo getKategorija() {
        return kategorija;
    }

    public void setKategorija(KategorijaVozilo kategorija) throws VoziloException {
        if(kategorija==null){
            throw new VoziloException("Greska");
        }
        this.kategorija = kategorija;
    }

    public LocalDateTime getDatumRegistracije() {
        return datumRegistracije;
    }

    public void setDatumRegistracije(LocalDateTime datumRegistracije) throws VoziloException {
       if(datumRegistracije==null||datumRegistracije.isAfter(LocalDateTime.now())){
           throw new VoziloException("Greska");
       }
        this.datumRegistracije = datumRegistracije;
    }

    public boolean isuSaobracaju() {
        return uSaobracaju;
    }

    public void setuSaobracaju(boolean uSaobracaju) {
        this.uSaobracaju = uSaobracaju;
    }

    public String getVlasnik() {
        return vlasnik;
    }

    public void setVlasnik(String vlasnik) throws VoziloException {
       if(vlasnik==null||vlasnik.isEmpty()||!vlasnik.contains(" ")){
           throw new VoziloException("Greska");
       }
        this.vlasnik = vlasnik;
    }

    public double getPredjenaKilometraza() {
        return predjenaKilometraza;
    }

    public abstract void setPredjenaKilometraza(double predjenaKilometraza) throws VoziloException;

    @Override
    public String toString() {
        return "Vozilo{" +
                "datumRegistracije=" + datumRegistracije +
                ", registracija='" + registracija + '\'' +
                ", vlasnik='" + vlasnik + '\'' +
                ", predjenaKilometraza=" + predjenaKilometraza +
                ", uSaobracaju=" + uSaobracaju +
                ", kategorija=" + kategorija +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Vozilo vozilo)) return false;
        return Objects.equals(registracija, vozilo.registracija);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(registracija);
    }
}
