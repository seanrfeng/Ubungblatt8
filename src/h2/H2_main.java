package h2;

public class H2_main {
    public static void main(String[] args) {
        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.println("Liste initial: " + myList.toValueString()); // 12,45,66,12,45,60

        boolean ins = myList.insertAfter(45, 4); // sollte hinter dem ersten 45 einfügen
        System.out.println("insertAfter(45,4) erfolgreich? " + ins);
        System.out.println("Liste nach Insert: " + myList.toValueString()); // 12,45,4,66,12,45,60

        Node found = myList.findFirst(45);
        System.out.println("Erste 45 gefunden bei Node mit value = " + (found != null ? found.value : "null"));

        boolean del = myList.delete(45); // löscht die erste 45
        System.out.println("delete(45) erfolgreich? " + del);
        System.out.println("Liste nach Delete: " + myList.toValueString()); // 12,4,66,12,45,60

        Node first = myList.getFirst();
        Node last = myList.getLast();
        System.out.println("First: " + (first != null ? first.value : "null") + ", Last: " + (last != null ? last.value : "null"));
    }
}