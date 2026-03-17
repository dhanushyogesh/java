import java.io.*;

class EB
{
    public static void main(String args[]) throws IOException
    {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("G  of  T");
        System.out.println("E  B");
        System.out.println("----------------------------");
        System.out.println(" Bill Receipt      Date : 10.2.26");
        System.out.println("----------------------------");

        System.out.print(" Enter the EB.No : ");
        String s1 = br.readLine();
        int a = Integer.parseInt(s1);

        System.out.print(" Enter the Customer name : ");
        String s2 = br.readLine();

        System.out.print(" Enter the previous unit : ");
        String s3 = br.readLine();
        int b = Integer.parseInt(s3);

        System.out.print(" Enter the current unit : ");
        String s4 = br.readLine();
        int c = Integer.parseInt(s4);

        System.out.println(" REPORT ");
        System.out.println(" Unit Consumed in January : ");

        int con = c - b;
        System.out.println(" Unit Consumed in January : " + con);

        int paid = con * 5;
        System.out.println(" Amount to be paid : " + paid + " Rupees");
    }
}