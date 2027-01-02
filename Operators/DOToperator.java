public class DOToperator {
    static int value = 10;
    int v = 20;
    public static void main(String[] args) {
        DOToperator obj = new DOToperator();
        obj.v = 50;
        System.out.println(obj.v);
        System.out.println(DOToperator.value);
    }
}
