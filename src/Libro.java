public class Libro<T> {

    private T id;
    private String titolo;
    private String autore;

    public Libro(T id, String titolo, String autore) {
        this.id = id;
        this.titolo = titolo;
        this.autore = autore;
    }

    public T getId() {
        return id;
    }
    public String getAutore() {
        return autore;
    }
    public String getTitolo() {
        return titolo;
    }

    public String toString() {
        return "ID Libro: " + id + " - " + titolo + "- " + autore;
    }


}
