package PracticeCode;
import  java.util.*;
import java.util.stream.Stream;
public class st {
    public static void main(String[] args) {
        List<Integer> list=Arrays.asList(1,2,3,4,5,6);
        int result=list.stream()
            .filter(n->n%2==0)
            .map(n->n*n)
            .reduce(0,(n,m)->n+m);
        // list.forEach(n->System.out.println(n));
        System.out.println(result);
    }
}
