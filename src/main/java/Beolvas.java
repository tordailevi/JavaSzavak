import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Beolvas {

    public Beolvas() {
        System.out.println("Hány szó van benne:\n"+hanySzoVanBenne(FileBeolvaso()));

        System.out.println("Hányban van betű:\n"+hanybanVanBetu(FileBeolvaso(),'e'));

        System.out.println("Első és utolsó betű felcserélve:"+egySzoElsoEsUtolsoFelcserelve(FileBeolvaso(),0));

        System.out.println("Van egyforma szó:"+vanEgyformaSzo(FileBeolvaso()));

    }

    public List<String> FileBeolvaso() {
        String tartalom;

        {
            try {
                tartalom = Files.readString(Path.of("szavakFile.txt"));

                String[] szavak = tartalom.split(";");

                return Arrays.asList(szavak);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    //Hány szó van benne.
    public int hanySzoVanBenne(List<String> lista){
        lista = FileBeolvaso();

        return lista.size();
    }
    //Leghosszabb szó.
    public String leghosszabbSzo(List<String> lista){
        lista = FileBeolvaso();
        String leghosszabbSzo = lista.get(0);
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).length() >= leghosszabbSzo.length() ) {
                leghosszabbSzo = lista.get(i);
            }
        }
        return leghosszabbSzo;
    }
    //Hányban van o.
    public int hanybanVanBetu(List<String> lista, char keresettBetu){
        lista = FileBeolvaso();
        int szamlalo = 0;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).charAt(i) == keresettBetu) {
                szamlalo++;
            }
        }
        return szamlalo;
    }
    //1 szó első utolsó kettő csere.
    public String egySzoElsoEsUtolsoFelcserelve(List<String> lista,int felcserelendoIndex){
        lista = FileBeolvaso();

        char[] karakter = lista.get(felcserelendoIndex).toCharArray();

        char temp = karakter[0];
        karakter[0] = karakter[karakter.length - 1];
        karakter[karakter.length - 1] = temp;

        return String.valueOf(karakter);
    }
    //Van egyforma szó.
    public boolean vanEgyformaSzo(List<String> lista){
        lista = FileBeolvaso();
        HashSet<String> szavakhalmaz = new HashSet<>();

        for (String s : lista) {
            szavakhalmaz.add(s);
        }

        return szavakhalmaz.size() != lista.size();
    }
    //Melyik betűből mennyi egy adott szóban vagy a teljes szövegben
}
