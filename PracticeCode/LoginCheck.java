public class LoginCheck {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java LoginCheck <username> <password>");
            return;
        }
        String user = args[0];
        String pass = args[1];
        if (user.equals("manoranjan") && pass.equals("bajigar")) {
            System.out.println("Login successful. Welcome " + user);
        } else {
            System.out.println("Invalid credentials.");
        }
    }
}