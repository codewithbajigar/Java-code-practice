package PracticeCode;

public class Gene {
    public static void main(String[] args) {
        hi<String> n=new hi<String>("Manoranjan");
        n.getS();
    }
}

class hi<E>  {
    public E s;

    hi(E s) {
        this.s=s;
    }
    public E getS() {
        return this.s;
    }
}
