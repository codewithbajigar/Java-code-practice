import java.util.*;

public class SetMap {
    public static void main(String[] args) {
        Set<Integer> set=new HashSet<>();
        set.add(10);
        set.add(12);
        set.add(23);
        System.out.println(set);
        Map<Integer,String> data=new HashMap<>();
        data.put(1,"Manoranjan Kumar");
        data.put(2, "Raushan Kumar");
        data.put(3, "Munnu Kumar");
        System.out.println(data);
        System.out.println(data.keySet());
        System.out.println(data.get(1));


    }
}
