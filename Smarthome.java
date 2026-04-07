

public class Smarthome {

    public static void main(String[] args) {
        double summe = 0.0;
        double durchsnitt = 0.0;
        double[] temperaturen = { 8.0, 4.5, 1.4, 2.3, 4.6, 7.3 };
        for (int index = 0; index < temperaturen.length; index++) {
            summe += temperaturen[index];
        }
        durchsnitt = summe / temperaturen.length;
        System.out.println("Summa" + summe);
        System.out.println("Durchschnittemperatur: " + durchsnitt);
        
        //Scanner scann = new Scanner(System.in);
        /*System.out.println("Enter the number ");
        int sc;
        sc = scann.nextInt(); */
    }
}