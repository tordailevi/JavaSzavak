import java.util.List;

public class Szo{
    List<Szo> szavak;
    String szo;

    public Szo(String szo) {
        this.szo = szo;
    }

    public Szo() {

    }

    public List<Szo> getSzavak() {
        return szavak;
    }

    public void hozzaad(Szo szo) {
        this.szavak.add(szo);
    }
}
