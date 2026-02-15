import java.util.ArrayList;

public class Foto {

    private int breedte;
    private int lengte; 
    private int dpi;

    private String omschrijving;
    private ArrayList<String> personen;

    public Foto(int breedte, int lengte, int dpi, String omschrijving) {
        this.breedte = breedte;
        this.lengte = lengte;
        this.dpi = dpi;
        this.omschrijving = omschrijving;
        this.personen = new ArrayList<>();
    }

    public int getBreedte()	{	
		return breedte; 
	}

    public int getLengte()	{ 
		return lengte;
	}
	
    public int getDpi()	{ 
		return dpi;
	}
	
    public String getOmschrijving()	{ 
		return omschrijving;
	}

    public void setBreedte(int breedte) {
        if (breedte > 0) this.breedte = breedte;
    }

    public void setLengte(int lengte) {
        if (lengte > 0) this.lengte = lengte;
    }

    public void setDpi(int dpi) {
        if (dpi > 0) this.dpi = dpi;
    }

    public void setOmschrijving(String omschrijving) {
        if (omschrijving != null) this.omschrijving = omschrijving;
    }

    public ArrayList<String> getPersonen() {
        return personen;
    }

    public void voegPersoonToe(String naam) {
        if (naam != null && !naam.trim().isEmpty()) personen.add(naam.trim());
    }

    public boolean verwijderPersoon(String naam) {
        if (naam == null) return false;
        return personen.remove(naam);
    }

    public boolean kanWordenAfgedrukt() {
        return dpi >= 150 && breedte >= 585 && lengte >= 878;
    }

    public boolean isGroepsfoto() {
        return personen.size() > 2;
    }
}
