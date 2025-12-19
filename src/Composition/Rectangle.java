package Composition;

public class Rectangle {
    private float l;
    private float L;

    public Rectangle(float L, float l){
        this.l = l;
        this.L=L;
    }

    public float aire(){
        return l*L;
    }

    public float perimetre(){
        return  (l+L)*2;
    }
}
