import java.awt.*;

class MyApp
{
    public static void main(String args[])
    {
        Frame f = new Frame();

        f.setTitle("My Apps");
        f.setSize(900, 500);
        f.setVisible(true);
        f.setLayout(null);

        Label l1 = new Label("Student Mark List");
        l1.setBounds(50, 100, 200, 30);
        f.add(l1);

        Label l2 = new Label("En. No");
        l2.setBounds(50, 150, 100, 30);
        f.add(l2);

        TextField t1 = new TextField(20);
        t1.setBounds(200, 150, 100, 30);
        f.add(t1);

        Label l3 = new Label("Name");
        l3.setBounds(50, 200, 100, 30);
        f.add(l3);

        TextField t2 = new TextField(20);
        t2.setBounds(200, 200, 100, 30);
        f.add(t2);

        Label l4 = new Label("JTM");
        l4.setBounds(50, 250, 100, 30);
        f.add(l4);

        TextField t3 = new TextField(20);
        t3.setBounds(200, 250, 100, 30);
        f.add(t3);

        Label l5 = new Label("OS");
        l5.setBounds(50, 300, 100, 30);
        f.add(l5);

        TextField t4 = new TextField(20);
        t4.setBounds(200, 300, 100, 30);
        f.add(t4);

        Label l6 = new Label("SE");
        l6.setBounds(50, 350, 100, 30);
        f.add(l6);

        TextField t5 = new TextField(20);
        t5.setBounds(200, 350, 100, 30);
        f.add(t5);

        Label l7 = new Label("Total");
        l7.setBounds(50, 400, 100, 30);
        f.add(l7);

        TextField t6 = new TextField(20);
        t6.setBounds(200, 400, 100, 30);
        f.add(t6);

        Label l8 = new Label("Average");
        l8.setBounds(50, 450, 100, 30);
        f.add(l8);

        TextField t7 = new TextField(20);
        t7.setBounds(200, 450, 100, 30);
        f.add(t7);

        Button b1 = new Button("Save");
        b1.setBounds(200, 500, 80, 30);
        f.add(b1);
    }
}