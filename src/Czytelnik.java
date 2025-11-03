import java.util.ArrayList;

public class Czytelnik {
    private ArrayList<Ksiazka> Ksiazki;



    public Czytelnik(String imie, String nazwisko) {
        super(imie, nazwisko);
        Ksiazki = new ArrayList<>();
        Ksiazki = new ArrayList<>();
    }
    public void wypozyczKsiazke(Ksiazka ksiazka){
        if(ksiazka.isczyWypozyczopna() == false) {
            ksiazka.setCzyWypozyczona(true);
            Ksiazki.add(ksiazka);
        }
        System.out.println(" nie da się  wypożyczyć");
    }

}
