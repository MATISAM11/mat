public class App {
    public static void main(String[] arg){

        petrol p = new petrol();
        electric e = new electric();

        e.sound();
        p.start();
        petrol.info();
        System.out.println(e.maxspeed);
        System.out.println(p.maxspeed);
        System.out.println(e.weight);
        System.out.println(p.weight);
        




    }
}
