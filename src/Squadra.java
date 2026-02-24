import java.util.ArrayList;

public class Squadra {

    ArrayList<Giocatore> giocatori = new ArrayList<>();
    String nomeSquadra;
    String identificativoSquadra;

    public Squadra(String nomeSquadra, String identificativoSquadra) {
        this.nomeSquadra = nomeSquadra;
        this.identificativoSquadra = identificativoSquadra;
    }

    public ArrayList<Giocatore> getGiocatori() {
        return giocatori;
    }
    public void setGiocatori(ArrayList<Giocatore> giocatori) {
        this.giocatori = giocatori;
    }


    public String getNomeSquadra() {
        return nomeSquadra;
    }
    public void setNomeSquadra(String nomeSquadra) {
        this.nomeSquadra = nomeSquadra;
    }


    public String getIdentificativoSquadra() {
        return identificativoSquadra;
    }
    public void setIdentificativoSquadra(String identificativoSquadra) {
        this.identificativoSquadra = identificativoSquadra;
    }

}
