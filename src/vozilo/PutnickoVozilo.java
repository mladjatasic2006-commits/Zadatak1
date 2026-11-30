package vozilo;

import vozilo.izuzeci.VoziloException;

public class PutnickoVozilo extends Vozilo{
   private int brojsedista;

    public int getBrojsedista() {
        return brojsedista;
    }

    public void setBrojsedista(int brojsedista) throws VoziloException {
        if(brojsedista<2||brojsedista>9){
            throw new VoziloException("Greska");
        }
        this.brojsedista = brojsedista;
    }

    @Override
    public void setPredjenaKilometraza(double km) throws VoziloException {
    //Kako da resim ovde problem,kada
        //bacam izuzetak u apstraktnoj metodi
        //u podklasi, kada dodam throwa VoziloException
        //nakon zagrada metode opet mi sse crveni
        //i tera me da kliknem "Add to whole hiearchy
        // " tako nesto
        if(km<0||km>500000){
        throw new VoziloException("Greska");
    }
    this.predjenaKilometraza=km;
    }//i da li se u okviru ove metode uvek
    //vrsi postavljanje vrednosti atributa na unetu
    //vrednost
}
