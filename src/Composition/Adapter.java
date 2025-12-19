package Composition;

public class Adapter implements Carre {

    private Rectangle rectangle;
    public Adapter(Rectangle rectangle){
        this.rectangle = rectangle;
    }

        
        @Override
        public float aire(){
            return rectangle.aire();
        }


        @Override
        public float perimetre(){
            return rectangle.perimetre();
        }

    }
