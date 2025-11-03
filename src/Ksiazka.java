public class Ksiazka {
     private int Id;
     private static int licznikKsiazek;
     private String Tytul;
     private String Autor;
     private Boolean czyWypozyczopna;



    public Ksiazka(String tytul, String autor) {
        licznikKsiazek++;
        this.Id = licznikKsiazek;
        this.Tytul = tytul;
        this.Autor = autor;
        czyWypozyczopna = false;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getTytul() {
        return Tytul;
    }

    public void setTytul(String tytul) {
        Tytul = tytul;
    }

    public static int getLicznikKsiazek() {
        return licznikKsiazek;
    }

    public static void setLicznikKsiazek(int licznikKsiazek) {
        Ksiazka.licznikKsiazek = licznikKsiazek;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String autor) {
        Autor = autor;
    }

    public Boolean getCzyWypozyczopna() {
        return czyWypozyczopna;
    }

    public void setCzyWypozyczopna(Boolean czyWypozyczopna) {
        this.czyWypozyczopna = czyWypozyczopna;
    }

    @Override
    public String toString() {
        return "Ksiazka{" +
                "idKsiazki=" + Id +
                ", tytul='" + Tytul + '\'' +
                ", autor=" + Autor +
                ", czyWypozyczona=" + czyWypozyczopna +
                '}';
    }
}
