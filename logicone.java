import java.io.*;

class Big
{
    public static void main(String args[]) throws IOException
    {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("Find the Biggest number");
        System.out.println("-----------------------");

        System.out.print("Enter A: ");
        String s1 = br.readLine();
        int a = Integer.parseInt(s1);

        System.out.print("Enter B: ");
        String s2 = br.readLine();
        int b = Integer.parseInt(s2);

        System.out.print("Enter C: ");
        String s3 = br.readLine();
        int c = Integer.parseInt(s3);

        System.out.print("Enter D: ");
        String s4 = br.readLine();
        int d = Integer.parseInt(s4);

        System.out.println("Result");

        if (a > b && a > c && a > d)
            System.out.println("Biggest no is " + a);
        else if (b > c && b > d)
            System.out.println("Biggest no is " + b);
        else if (c > d)
            System.out.println("Biggest no is " + c);
        else
            System.out.println("Biggest no is " + d);
    }
}