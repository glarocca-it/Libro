import java.util.*;

public class Biblioteca {

    private List<Libro<?>> libriDisponibili = new ArrayList<>();
    private Set<String> utenti = new HashSet<>();
    private Map<String, Stack<Libro<?>>> affitti = new HashMap<>();
    private Queue<Libro<?>> resi = new LinkedList<>();


    public List<Libro<?>> getLibro() {
        return libriDisponibili;
    }

    public void aggiungiLibro(Libro<?> libro) {
        libriDisponibili.add(libro);
    }

   public void rimuoviLibro(Object id) {
       libriDisponibili.removeIf(libro -> libro.getId().equals(id));
    }

    public void registraUtente(String nome) {
        utenti.add(nome);
    }

    public void prestaLibro(String utente, Libro<?> libro) {
        if (!utenti.contains(utente)) {
            System.out.println("Utente non registrato");
            return;
        }
            if(!libriDisponibili.contains(libro)) {
                System.out.println("Libro non disponibile");
                return;
            }

            libriDisponibili.remove(libro);
            affitti.putIfAbsent(utente, new Stack<>());
            affitti.get(utente).push(libro);
            System.out.print("Libro prestato a: " + utente + ": " + libro);
        }

        public void restauraLibro(String utente) {
           if(affitti.containsKey(utente) && !affitti.get(utente).isEmpty()){
               Libro<?> libroRestaurato = affitti.get(utente).pop();
               resi.add(libroRestaurato);
               System.out.println("Libro da restaurare: " + utenti);
           } else {
             System.out.println("Nessun libro da restaurare per " + utente);
           }
        }

        public void stampaStatoBiblioteca() {
        System.out.print("Libri disponibili: " +  libriDisponibili);
        System.out.print("Utenti registrati: " + utenti);
        System.out.print("Prestiti: " + affitti);
        System.out.print("Libri restituiti: " + resi);
        }
    }



