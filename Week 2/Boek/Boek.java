public class Boek {

    private String titel;
    private String auteur;
    private boolean hardcover;
    private double aanschafprijs;
    private int paginas;
    private int aantalKeerGelezen;

    public Boek(String titel, String auteur, boolean hardcover, double aanschafprijs, int paginas) {
        this.titel = titel;
        this.auteur = auteur;
        this.hardcover = hardcover;
        this.aanschafprijs = aanschafprijs;
        this.paginas = paginas;
        this.aantalKeerGelezen = 0;
    }

    public String getTitel() {
		return titel;
		}
		
    public String getAuteur() {
		return auteur;
		}
		
    public boolean isHardcover() {
		return hardcover;
		}
		
    public double getAanschafprijs() {
		return aanschafprijs;
		}
		
    public int getPaginas() {
		return paginas;
		}
		
    public int getAantalKeerGelezen() {
		return aantalKeerGelezen;
		}

    public void verhoogAantalGelezen() {
        aantalKeerGelezen++;
    }

    public double berekenLeestijdMinuten() {
        return paginas / 0.8;
    }

    public String leesAdvies() {
        double minuten = berekenLeestijdMinuten();

        if (minuten < 61) {
            return "Dit kan je prima lezen";
        } else if (minuten <= 240) {
            return "Weet je het zeker dat je dit nu wilt gaan lezen?";
        } else {
            return "Dit kun je maar beter niet meer gaan lezen";
        }
    }
}
