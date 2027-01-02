public class BitwiseOperator {
    public static void main(String[] args) {
        int a = 10, b = 5;
        System.out.println("AND : " +( a & b));
        System.out.println("OR : " +( a | b));
        System.out.println("XOR : " +( 4 ^ 5));
        System.out.println("LEFT SIFT : " +(5 << 2));
        System.out.println("RIGHT SIFT : " +( 5 >> 2));
        System.out.println("RIGHT SIFT : " +( 5 >>> 2));
    }
}
