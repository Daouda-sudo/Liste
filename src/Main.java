
    public class Main {
        public static void main(String[] args) {
            Liste l = new Liste();

            l.accodamento("mela");
            l.accodamento("banana");
            l.accodamento("mela");
            l.accodamento("arancia");
            l.stampa();

            System.out.println("Lettura indice 1: " + l.lettura(1));

            System.out.println("Ricerca 'mela': " + l.ricerca("mela"));

            l.inserimento("kiwi", 2);
            l.stampa();

            l.resetCursor();
            System.out.println("Visita 1: " + l.visita());
            System.out.println("Visita 2: " + l.visita());
            System.out.println("Visita 3: " + l.visita());

            l.eliminazione(0);
            l.stampa();

            l.eliminazioneCompleta("mela");
            l.stampa();

            System.out.println("Size finale: " + l.getSize());
        }
    }
//