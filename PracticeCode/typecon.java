package PracticeCode;
class typecon{
    public static void main(String[] args) {

        // Wideing 
        byte a=127;
        int b= a;
        float c=b;
        double d=c;
        String s="Manoranjan Kumar"+" Roll number:"+25+" College Name:"+"MCPE";
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(s);
        System.out.println("String :");
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());

        // Narrowing 
        int num=100;
        String str=String.valueOf(num);
        System.out.println(str);
        Double dub=Double.valueOf(num);
        System.out.println(dub);
        int i=Integer.valueOf(num);
        System.out.println(i);

        char arr[]=s.toCharArray();

        
        for(char st:arr){
            System.out.print(st+"-");

        }
    }
}
