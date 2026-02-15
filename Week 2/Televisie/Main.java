public class Main {
    public static void main(String[] args) {
        Televisie tv = new Televisie("Samsung", "Q90");

        tv.setKanaal(10);
        tv.volumeOmhoog();

        tv.stelKinderslotIn("0000");
        System.out.println("Kinderslot aan: " + tv.isKinderslotAan());

        System.out.println("Kanaal wijzigen gelukt? " + tv.setKanaal(12));
        System.out.println("Kinderslot verwijderen fout? " + tv.verwijderKinderslot("1234"));
        System.out.println("Kinderslot verwijderen goed? " + tv.verwijderKinderslot("0000"));

        System.out.println("Kanaal wijzigen gelukt? " + tv.setKanaal(12));
        System.out.println("Huidig kanaal: " + tv.getKanaal());
    }
}
