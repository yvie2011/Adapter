package Composition;

public class Client {
    public static void main(String[] args) {
        
    
    
    Rectangle  rectangle = new Rectangle(12, 6);
    Carre uncarre = new Adapter(rectangle);

    System.out.println("la surface de ce carre est :"+uncarre.aire());
    System.out.println("le perimetre  de  ce carre est :"+uncarre.perimetre());

    
    }

}
