public class Main {
    public static void main(String[] args) {
        Boek jk = new Boek("Harry Potter", "J.K. Rowling", true, 19.99, 300);

        System.out.println("Leestijd: " + jk.berekenLeestijdMinuten());
        System.out.println(jk.leesAdvies());

        jk.verhoogAantalGelezen();
        System.out.println("Aantal keer gelezen: " + jk.getAantalKeerGelezen());
    }
}
