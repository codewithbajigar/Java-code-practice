class M {
    public static void main(String[] args) {
        System.out.println("Original main");
        main(10);
        main(10.0f);
        main("Manoranjan");
    }
    public static void main(String a) {
        System.out.println("Overloaded main");
        System.out.println(a);
    }
    public static void main(int a) {
        System.out.println("Overloaded main");
        System.out.println(a);
    }
    public static void main(float a) {
        System.out.println("Overloaded main");
        System.out.println(a);
    }
    
}