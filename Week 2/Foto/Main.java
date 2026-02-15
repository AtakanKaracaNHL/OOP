public class Main {
    public static void main(String[] args) {
        Foto f = new Foto(600, 900, 150, "Vakantie");
        f.voegPersoonToe("Ali");
        f.voegPersoonToe("Ayse");
        f.voegPersoonToe("Mehmet");

        System.out.println("Afdrukbaar: " + f.kanWordenAfgedrukt());
        System.out.println("Groepsfoto: " + f.isGroepsfoto());
    }
}
