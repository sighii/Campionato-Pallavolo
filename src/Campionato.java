import java.util.ArrayList;

public class Campionato {

    private String nome;

    private ArrayList<Squadra> squadre = new ArrayList();
    private ArrayList<Partita> partite = new ArrayList();

    public Campionato(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }


    public ArrayList<Squadra> getSquadre() {
        return squadre;
    }
    public void setSquadre(ArrayList<Squadra> squadre) {
        this.squadre = squadre;
    }


    public ArrayList<Partita> getPartite() {
        return partite;
    }
    public void setPartite(ArrayList<Partita> partite) {
        this.partite = partite;
    }
}
