import java.awt.*;

class Arith
{
    public static void main(String args[])
    {
        Frame f = new Frame();

        f.setTitle("My App - Arith");
        f.setSize(350,300);
        f.setLayout(null);
        f.setVisible(true);

        Label l1 = new Label("Arithmetic Operations");
        f.add(l1);
        l1.setBounds(50,50,200,30);

        Label l2 = new Label("Enter No 1");
        f.add(l2);
        l2.setBounds(50,100,80,30);

        TextField t1 = new TextField(20);
        f.add(t1);
        t1.setBounds(150,100,80,30);

        Label l3 = new Label("Enter No 2");
        f.add(l3);
        l3.setBounds(50,150,80,30);

        TextField t2 = new TextField(20);
        f.add(t2);
        t2.setBounds(150,150,80,30);

        Label l4 = new Label("Result");
        f.add(l4);
        l4.setBounds(50,200,80,30);

        TextField t3 = new TextField(20);
        f.add(t3);
        t3.setBounds(150,200,80,30);

        Button b1 = new Button("ADD");
        f.add(b1);
        b1.setBounds(50,250,50,30);

        Button b2 = new Button("SUB");
        f.add(b2);
        b2.setBounds(100,250,50,30);

        Button b3 = new Button("MUL");
        f.add(b3);
        b3.setBounds(150,250,50,30);

        Button b4 = new Button("DIV");
        f.add(b4);
        b4.setBounds(200,250,50,30);
    }
}