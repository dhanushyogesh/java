import java.io.*;

class Inter {
    public static void main(String args[]) throws Exception {

        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("bhuvi International Private Ltd");
        System.out.println("T.Nagar, Chennai, TN");
        System.out.println("--------------------------------------");
        System.out.println("Employee Payroll System");

        System.out.println("Enter Employee Id:");
        String s1 = br.readLine();
        int empId = Integer.parseInt(s1);

        System.out.println("Enter Employee Name:");
        String empName = br.readLine();

        System.out.println("Enter The Salary:");
        String s3 = br.readLine();
        int salary = Integer.parseInt(s3);

        System.out.println("----------- Income -----------");

        int bonus = salary * 20 / 100;
        System.out.println("Bonus (20% of Salary): Rs " + bonus);

        int increment = salary * 10 / 100;
        System.out.println("Increment (10% of Salary): Rs " + increment);

        int grossPay = salary + bonus + increment;
        System.out.println("Gross Pay: Rs " + grossPay);

        System.out.println("----------- Expenditure -----------");

        int rental = salary * 3 / 100;
        System.out.println("Rental (3% of Salary): Rs " + rental);

        int lic = salary * 2 / 100;
        System.out.println("LIC (2% of Salary): Rs " + lic);

        int netPay = grossPay - (rental + lic);
        System.out.println("Net Pay (Take Home): Rs " + netPay);
    }
}