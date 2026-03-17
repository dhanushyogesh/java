import java.awt.*;

class Course
{
    public static void main(String args[])
    {
        Frame f = new Frame();

        f.setTitle("Application");
        f.setSize(500,700);
        f.setLayout(new FlowLayout());

        Label l1 = new Label("Select your course");
        f.add(l1);

        Checkbox cb1 = new Checkbox("BCA (FSD)");
        f.add(cb1);

        Checkbox cb2 = new Checkbox("BSc AI & DS");
        f.add(cb2);

        Checkbox cb3 = new Checkbox("B.Com");
        f.add(cb3);

        f.setVisible(true);
    }
}