package Multithreading;
import java.util.concurrent.atomic.AtomicReference;;
class SeatBooking{
    AtomicReference<String> seat = new AtomicReference<>("Empty");
    boolean seatBook(String name){
        String currentName = seat.get();

        if(!currentName.equals("Empty")){
            return  false;
        }
        return seat.compareAndSet("Empty", name);
    }
}
public class AtomicReferenceClass {
    public static void main(String[] args) {
        SeatBooking seatBook = new SeatBooking();
        Thread t1 = new Thread(() ->{
            boolean book = seatBook.seatBook("Manoranjan Kumar.");
            System.out.println("Seat booked ? :"+book);
        });
        Thread t2 = new Thread(() ->{
            boolean book = seatBook.seatBook("Munnu Kumar.");
            System.out.println("Seat booked ? :"+book);
        });
        Thread t3 = new Thread(() ->{
            boolean book = seatBook.seatBook("Dharam Kumar.");
            System.out.println("Seat booked ? :"+book);
        });
        Thread t4 = new Thread(() ->{
            boolean book = seatBook.seatBook("Raushan Kumar.");
            System.out.println("Seat booked ? :"+book);
        });
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        try{
            Thread.sleep(1000);
        }catch(InterruptedException e){}
        System.out.println("Seat is booked by "+seatBook.seat);
    }
}
