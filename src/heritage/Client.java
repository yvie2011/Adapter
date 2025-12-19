package heritage;

public class Client {
    public static void main(String[] args) {
        
        Carre  adapter = new Adapter(4,6);

        System.out.println("l'aire de cette figure est: "+adapter.aire());
        System.out.println("le  perimetre de cette figure est: "+adapter.perimetre());

    }
    
}
