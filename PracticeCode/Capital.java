import  java.util.*;
public class Capital {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("Manoranjan","munnu","Raushan");
        List<String> ans=list.stream().map(a->a.toUpperCase()).toList();
        list.forEach(i->System.out.println(i.toUpperCase()));

        System.out.println(ans);
    }
}
