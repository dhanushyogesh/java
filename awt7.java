import java.awt.*;

class MyApp
{
    public static void main(String args[])
    {
        Frame f = new Frame();

        f.setTitle("My Apps");
        f.setSize(500,600);
        f.setLayout(null);

        Label l1 = new Label("Takshashila University Ongur");
        f.add(l1);
        l1.setBounds(150,20,250,30);

        Label l2 = new Label("Tindivanam Villupuram");
        f.add(l2);
        l2.setBounds(150,60,250,30);

        Label l3 = new Label("Application Form - 2027");
        f.add(l3);
        l3.setBounds(150,100,250,30);

        Label l4 = new Label("Application No:");
        f.add(l4);
        l4.setBounds(100,150,100,30);

        TextField t1 = new TextField(20);
        f.add(t1);
        t1.setBounds(220,150,150,30);

        Label l5 = new Label("Student Name:");
        f.add(l5);
        l5.setBounds(100,200,100,30);

        TextField t2 = new TextField(20);
        f.add(t2);
        t2.setBounds(220,200,150,30);

        Label l6 = new Label("Programme:");
        f.add(l6);
        l6.setBounds(100,250,100,30);

        TextField t3 = new TextField(30);
        f.add(t3);
        t3.setBounds(220,250,150,30);

        Button b1 = new Button("Save");
        f.add(b1);
        b1.setBounds(200,320,80,30);

        f.setVisible(true);
    }
}