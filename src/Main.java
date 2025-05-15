import java.util.*;

public class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Libro<String> libro1 = new Libro<>("ISBN0005", "La profezia dell'Armadillo", "Zerocalcare");
        Libro<String> libro2 = new Libro<>("ISBN8705", "Gazzeladre", "Ken Follet");
        Libro<String> libro3 = new Libro<>("ISBN0033", "Il nome della rosa", "Umberto Eco");

        biblioteca.aggiungiLibro(libro1);
        biblioteca.aggiungiLibro(libro2);
        biblioteca.aggiungiLibro(libro3);

        biblioteca.registraUtente("Alessio Verdi");
        biblioteca.registraUtente("Fabio Rossi");
        biblioteca.registraUtente("Vera Bianchi");
        biblioteca.registraUtente("Leo Fili");

        biblioteca.stampaStatoBiblioteca();

        biblioteca.prestaLibro("Vera Bianchi", libro2);
        biblioteca.prestaLibro("Fabio Rossi", libro1);
        biblioteca.prestaLibro("Leo Fili", libro3);
        biblioteca.prestaLibro("Alessio Verdi", libro1);

        biblioteca.stampaStatoBiblioteca();

        biblioteca.restauraLibro("Vera Bianchi");

        biblioteca.stampaStatoBiblioteca();

        List<Libro<?>> ordinatiPerTitolo = (List<Libro<?>>) biblioteca.getLibro();
        ordinatiPerTitolo.sort(new Comparator<Libro<?>>() {
            @Override
            public int compare(Libro<?> l1, Libro<?> l2) {
                return l1.getTitolo().compareTo(l2.getTitolo());
            }
        });


    for(Libro<?> libro : ordinatiPerTitolo) {
        System.out.print(libro);
    }



    }
}