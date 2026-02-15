public class LEDStrip {

    private int r, g, b; 
    private int dimmer;

    public LEDStrip() {
        r = 0; g = 0; b = 0;
        dimmer = 255;
    }

    public int getR() {
		return r;
		}
		
    public int getG() {
		return g;
		}
		
    public int getB() {
		return b;
		}
		
    public int getDimmer() {
		return dimmer;
		}

    public void setR(int r) {
		this.r = clamp255(r);
		}
		
    public void setG(int g) {
		this.g = clamp255(g);
		}
		
    public void setB(int b) {
		this.b = clamp255(b);
		}
		
    public void setDimmer(int dimmer) {
		this.dimmer = clamp255(dimmer);
		}

    public boolean setKleurTekst(String kleur) {
        if (kleur == null)
			return false;
		
        String color = kleur.trim().toLowerCase();

        if (color.equals("rood")) {
			setRGB(255, 0, 0);
			}
        else if (color.equals("groen"))	{
			setRGB(0, 255, 0);
			}
			
        else if (color.equals("blauw"))	{
			setRGB(0, 0, 255);
			}
			
        else if (color.equals("paars"))	{
			setRGB(255, 0, 255);
			}
			
        else if (color.equals("oranje"))	{
			setRGB(255, 165, 0);
			}
			
        else if (color.equals("zon")) {
			setRGB(201, 141, 38);
			}
			
        else return false;

        return true;
    }

    public String getKleurTekst() {
        if (r == 255 && g == 0 && b == 0)
			return "Rood";
		
        if (r == 0 && g == 255 && b == 0)
			return "Groen";
		
        if (r == 0 && g == 0 && b == 255)
			return "Blauw";
		
        if (r == 255 && g == 0 && b == 255)
			return "Paars";
		
        if (r == 255 && g == 165 && b == 0)
			return "Oranje";
		
        if (r == 201 && g == 141 && b == 38)
			return "Zon";
		
        return "Onbekend";
    }

    public void setDimmerPercentage(int percent) {
        if (percent < 0) percent = 0;
        if (percent > 100) percent = 100;
        dimmer = (percent * 255) / 100;
    }

    private void setRGB(int r, int g, int b) {
        this.r = clamp255(r);
        this.g = clamp255(g);
        this.b = clamp255(b);
    }

    private int clamp255(int v) {
        if (v < 0)
			return 0;
		
        if (v > 255)
			return 255;
		
        return v;
    }
}
