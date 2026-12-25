import java.applet.Applet;
import java.awt.Graphics;
public class HelloApplet extends Applet {
 public void paint(Graphics g) {
 g.drawString("Hello from Applet", 20, 30);
 }
 public static void main(String[] args) {
    HelloApplet n=new HelloApplet();
    System.out.println(n);
 }
}
