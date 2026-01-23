public class Liste {
    private int size;
    private Nodo head;
    private Nodo cursor;

    public Liste() {
        this.size = 0;
        this.head = null;
        this.cursor = null;
    }

    public String visita() {
        if (this.cursor == null) {
            return null;
        }
        String valore = this.cursor.getValore();
        this.cursor = this.cursor.getNext();
        return valore;
    }

    public void resetCursor() {
        this.cursor = this.head;
    }

    public String lettura(int indice) {
        if (indice < 0 || indice >= this.size) {
            throw new IndexOutOfBoundsException("Indice " + indice + " non valido. Size: " + size);
        }
        Nodo temp = this.head;
        for (int i = 0; i < indice; i++) {
            temp = temp.getNext();
        }
        return temp.getValore();
    }

    public int ricerca(String valore) {
        Nodo temp = this.head;
        for (int i = 0; i < this.size; i++) {
            if (temp.getValore().equals(valore)) {
                return i;
            }
            temp = temp.getNext();
        }
        return -1;
    }

    public void inserimento(String valore, int indice) {
        if (indice < 0 || indice > this.size) {
            throw new IndexOutOfBoundsException("Indice " + indice + " non valido per inserimento. Size: " + size);
        }

        Nodo nuovoNodo = new Nodo(valore);

        if (indice == 0) {
            nuovoNodo.setNext(this.head);
            this.head = nuovoNodo;
        } else {
            Nodo temp = this.head;
            for (int i = 0; i < indice - 1; i++) {
                temp = temp.getNext();
            }
            nuovoNodo.setNext(temp.getNext());
            temp.setNext(nuovoNodo);
        }
        this.size++;
    }

    public void accodamento(String valore) {
        inserimento(valore, this.size);
    }

    public void eliminazione(int indice) {
        if (indice < 0 || indice >= this.size) {
            throw new IndexOutOfBoundsException("Indice " + indice + " non valido per eliminazione. Size: " + size);
        }

        if (indice == 0) {
            this.head = this.head.getNext();
        } else {
            Nodo temp = this.head;
            for (int i = 0; i < indice - 1; i++) {
                temp = temp.getNext();
            }
            Nodo daEliminare = temp.getNext();
            temp.setNext(daEliminare.getNext());
        }
        this.size--;
        this.cursor = null;
    }

    public void eliminazioneCompleta(String valore) {
        while (this.head != null && this.head.getValore().equals(valore)) {
            this.head = this.head.getNext();
            this.size--;
        }

        Nodo current = this.head;
        while (current != null && current.getNext() != null) {
            if (current.getNext().getValore().equals(valore)) {
                current.setNext(current.getNext().getNext());
                this.size--;
            } else {
                current = current.getNext();
            }
        }

        this.cursor = null;
    }

    public int getSize() {
        return size;
    }

    public void stampa() {
        if (head == null) {
            System.out.println("[]");
            return;
        }
        Nodo temp = head;
        System.out.print("[");
        while (temp != null) {
            System.out.print(temp.getValore());
            if (temp.getNext() != null) System.out.print(", ");
            temp = temp.getNext();
        }
        System.out.println("]");
    }
}
