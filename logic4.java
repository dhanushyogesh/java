import java.io.*;

class Table
{
    public static void main(String args[]) throws IOException
    {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("Table program");
        System.out.println("Enter the table no:");

        String s1 = br.readLine();
        int n = Integer.parseInt(s1);

        System.out.println(n + "th table");

        int i = 1;
        while(i <= 10)
        {
            System.out.println(i + " * " + n + " = " + (i * n));
            i++;           }
    }
}