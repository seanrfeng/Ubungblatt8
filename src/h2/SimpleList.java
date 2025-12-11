package h2;

public class SimpleList {
    public Node head;

    public SimpleList() {
        // Kopfknoten speichert Dummywert Integer.MIN_VALUE
        this.head = new Node(Integer.MIN_VALUE);
    }

    // liefert den Node, der den ersten echten Wert speichert (oder null, wenn leer)
    public Node getFirst() {
        return this.head.next;
    }

    // liefert den letzten Node (oder null, wenn leer)
    public Node getLast() {
        if (this.head.next == null) return null;
        Node cur = this.head.next;
        while (cur.next != null) {
            cur = cur.next;
        }
        return cur;
    }

    // hängt newValue ans Ende an
    public void append(int newValue) {
        Node newNode = new Node(newValue);
        Node last = this.head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
    }

    // findet das erste Vorkommen eines Knotens mit value, liefert den Node oder null
    public Node findFirst(int value) {
        Node cur = this.head.next; // Kopfknoten überspringen
        while (cur != null) {
            if (cur.value == value) return cur;
            cur = cur.next;
        }
        return null;
    }

    // fügt newValue direkt hinter dem ersten Knoten mit preValue ein
    // gibt true zurück, wenn erfolgreich, sonst false
    public boolean insertAfter(int preValue, int newValue) {
        Node pre = findFirst(preValue);
        if (pre == null) return false;
        Node newNode = new Node(newValue);
        newNode.next = pre.next;
        pre.next = newNode;
        return true;
    }

    // löscht das erste Vorkommen eines Knotens mit value (Kopf darf nicht gelöscht werden)
    // gibt true zurück, wenn gelöscht wurde, sonst false
    public boolean delete(int value) {
        Node prev = this.head;
        Node cur = this.head.next;
        while (cur != null) {
            if (cur.value == value) {
                // lösche cur
                prev.next = cur.next;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    // Hilfsmethode: Ausgabe der Liste (nur für Tests / Debug)
    public String toValueString() {
        StringBuilder sb = new StringBuilder();
        Node cur = this.head.next;
        boolean first = true;
        while (cur != null) {
            if (!first) sb.append(",");
            sb.append(cur.value);
            first = false;
            cur = cur.next;
        }
        return sb.toString();
    }
}
