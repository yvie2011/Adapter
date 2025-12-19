package heritage;

public class Adapter extends Rectangle implements Carre {
    
    public Adapter(float l, float L){
        super(L,l);
    }

    public float aire(){
        return super.aire();
    }

    public float perimetre(){
        return super.perimetre();
    }
}