
class AdvanceCal{
    public AdvanceCal(){
        System.out.println("Hello Bajigar , I am advanceCall from new Advance call.");
    }
}
class HighLevelAdvaceCall extends  AdvanceCal{
    HighLevelAdvaceCall(){
        
        System.out.println("Hello Manoranjan ! Iam from HighjLevelAdvance call");
    }

}
public class SimpleCal {
    public static void main(String[] args) {
            new AdvanceCal();
            new AdvanceCal();
            new HighLevelAdvaceCall();
    }

    
}
