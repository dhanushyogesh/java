import java.awt.*;

class LoginDemo
{
    public static void main(String args[])
    {
        Frame f = new Frame();

        f.setTitle("Login Page");
        f.setSize(500,700);
        f.setLayout(new FlowLayout());
        f.setVisible(true);

        Label l1 = new Label("User Name");
        f.add(l1);

        TextField t1 = new TextField(20);
        f.add(t1);

        Label l2 = new Label("Password");
        f.add(l2);

        TextField t2 = new TextField(20);
        f.add(t2);

        Button b1 = new Button("Login");
        f.add(b1);

        Button b2 = new Button("Logout");
        f.add(b2);
    }
}