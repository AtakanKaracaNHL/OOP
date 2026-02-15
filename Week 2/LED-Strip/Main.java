public class Main {
    public static void main(String[] args) {
        LEDStrip led = new LEDStrip();

        System.out.println(led.setKleurTekst("rood"));  
        System.out.println(led.getKleurTekst());     

        System.out.println(led.setKleurTekst("geel"));  
        led.setDimmerPercentage(50);
        System.out.println(led.getDimmer());            
    }
}
