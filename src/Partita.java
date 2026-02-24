public class Partita {

    String nomeSqCasa;
    String nomeSqOspite;

    String data;

    int punteggioCasa;
    int punteggioOspite;
    int setVintiCasa;
    int setVintiOspite;

    public  Partita(String nomeSqCasa, String nomeSqOspite, String data, int punteggioCasa, int punteggioOspite, int setVintiCasa, int setVintiOspite) {
        this.nomeSqCasa = nomeSqCasa;
        this.nomeSqOspite = nomeSqOspite;
        this.data = data;
        this.punteggioCasa = punteggioCasa;
        this.punteggioOspite = punteggioOspite;
        this.setVintiCasa = setVintiCasa;
        this.setVintiOspite = setVintiOspite;

    }

    public String getNomeSqCasa() {
        return nomeSqCasa;
    }
    public void setNomeSqCasa(String nomeSqCasa) {
        this.nomeSqCasa = nomeSqCasa;
    }


    public String getNomeSqOspite() {
        return nomeSqOspite;
    }
    public void setNomeSqOspite(String nomeSqOspite) {
        this.nomeSqOspite = nomeSqOspite;
    }


    public String getData() {
        return data;
    }
    public void setData(String data) {
        this.data = data;
    }


    public int getPunteggioCasa() {
        return punteggioCasa;
    }
    public void setPunteggioCasa(int punteggioCasa) {
        this.punteggioCasa = punteggioCasa;
    }


    public int getPunteggioOspite() {
        return punteggioOspite;
    }
    public void setPunteggioOspite(int punteggioOspite) {
        this.punteggioOspite = punteggioOspite;
    }


    public int getSetVintiCasa() {
        return setVintiCasa;
    }
    public void setSetVintiCasa(int setVintiCasa) {
        this.setVintiCasa = setVintiCasa;
    }


    public int getSetVintiOspite() {
        return setVintiOspite;
    }
    public void setSetVintiOspite(int setVintiOspite) {
        this.setVintiOspite = setVintiOspite;
    }

}
