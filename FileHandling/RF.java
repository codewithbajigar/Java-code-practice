import java.io.*;
public class RF {
    public static void main(String[] args) throws IOException{
        //read characters one by one
        FileReader fr=new FileReader("hi.txt");
        int c;
        while ((c=fr.read())!=-1) {
            System.out.print((char)c);
        }
        fr.close();
        System.out.println();
        // read line
        BufferedReader r=new BufferedReader(new FileReader("hi.txt"));
        String ch=r.readLine();
        System.out.println(ch);
        r.close();

        PrintWriter p=new PrintWriter("hello.txt");
        p.println("Hi manoranjan");
        System.out.println(p.getClass());
        p.close();
        File f=new File("hello.txt");
        System.out.println(f.getAbsolutePath());
        System.out.println(f.getFreeSpace());
        System.out.println(f.length()
    
    
    
    
    
    
    
    
    
    
    );
    }
}
