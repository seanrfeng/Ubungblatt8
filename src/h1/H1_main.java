package h1;

public class H1_main {
    public static void main(String[] args) {
        Bruch b1 = new Bruch(25, 5);
        System.out.println("vorher b1 = " + b1);
        b1.shorten();
        System.out.println("nach shorten b1 = " + b1); // erwartet 5/1

        Bruch b2 = new Bruch(8, 12);
        b2.shorten();
        System.out.println("8/12 -> " + b2); // erwartet 2/3

        Bruch b3 = new Bruch(5, 3);
        Bruch b4 = new Bruch(15, 9);
        System.out.println("5/3 und 15/9 gleich? " + b3.hasSameValueAs(b4)); // true

        Bruch b5 = new Bruch(-2, -4);
        b5.shorten();
        System.out.println("-2/-4 gekürzt -> " + b5); // 1/2 (Vorzeichen normalisiert)
    }
}
