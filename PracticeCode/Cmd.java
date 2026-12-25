package PracticeCode;
class Cmd{
    public static void main(String args[]){
        System.out.println("Number of parameter:"+args.length);
        for(int i=0;i<args.length;i++){
            System.out.println("Index "+i+" :"+args[i]);
        }
    } 
}