public class App {
    public static void main(String[] args) throws Exception {
       Bil bil1 = new Bil("ABC123", "Volvo", "245 GL", 1983);
        IO.println(bil1);

        //ökar hastigheten med 50
        bil1.ökaHastighet(50);
        IO.println("Efter att ha ökat hastigheten: "+bil1.getHastighet());

        //minskar hastigheten med 20
        bil1.bromsa(20);
        IO.println("Efter att ha bromsat: "+bil1.getHastighet());

        try{
        //ökar hastigheten med -10
        bil1.ökaHastighet(-10);
        IO.println("Efter att ha försökt öka hastigheten med -10: "+bil1.getHastighet());
        } catch (IllegalArgumentException e) {
            IO.println("Fel: " + e.getMessage());
        }

        //Detta ska också ge exception
        try{
            Bil bil2 = new Bil("","Volvo","245 GLU",0);
        } catch (IllegalArgumentException e) {
            IO.println("Fel när bil2 skapades: " + e.getMessage());
        }
    }
}
