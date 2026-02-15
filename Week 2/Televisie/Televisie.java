public class Televisie {

    private String merk;
    private String model;

    private int volume;
    private int kanaal;

    private boolean kinderslotAan;
    private String kinderslotCode;

    public Televisie(String merk, String model) {
        this.merk = merk;
        this.model = model;
        this.volume = 20;
        this.kanaal = 1;
        this.kinderslotAan = false;
        this.kinderslotCode = null;
    }

    public String getMerk() {
		return merk;
		}
    public String getModel() {
		return model;
		}
    public int getVolume() {
		return volume;
		}
    public int getKanaal() {
		return kanaal;
		}
    public boolean isKinderslotAan() {
		return kinderslotAan;
		}

    public void volumeOmhoog() {
        if (volume < 100) volume++;
    }

    public void volumeOmlaag() {
        if (volume > 0) volume--;
    }

    public void setVolume(int nieuwVolume) {
        if (nieuwVolume < 0) nieuwVolume = 0;
        if (nieuwVolume > 100) nieuwVolume = 100;
        volume = nieuwVolume;
    }

    public boolean kanaalOmhoog() {
        if (kinderslotAan)
			return false;
		
        if (kanaal < 75) kanaal++;
        return true;
    }

    public boolean kanaalOmlaag() {
        if (kinderslotAan)
			return false;
		
        if (kanaal > 1) kanaal--;
        return true;
    }

    public boolean setKanaal(int nieuwKanaal) {
        if (kinderslotAan)
			return false;
		
        if (nieuwKanaal < 1 || nieuwKanaal > 75)
			return false;
		
        kanaal = nieuwKanaal;
        return true;
    }

    public boolean stelKinderslotIn(String code) {
        if (!isGeldigeCode(code))
			return false;
		
        kinderslotAan = true;
        kinderslotCode = code;
        return true;
    }

    public boolean verwijderKinderslot(String code) {
        if (!kinderslotAan)
			return true;
		
        if (kinderslotCode != null && kinderslotCode.equals(code)) {
            kinderslotAan = false;
            kinderslotCode = null;
            return true;
        }
        return false;
    }

    private boolean isGeldigeCode(String code) {
        if (code == null || code.length() != 4)
			return false;
		
        for (int digit = 0; digit < 4; i++) {
            char ceck = code.charAt(i);
            if (num < '0' || num > '9')
				return false;
        }
        return true;
    }
}
