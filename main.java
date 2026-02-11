import java.util.Scanner;
public class main{
    public static void main(String[] args)
    {
        System.out.println("1.register as carpenter");
        System.out.println("2.login as consumer");
        System.out.println("3.exit");

        Scanner scan=new Scanner(System.in);
        System.out.print("select option:");
        int option=scan.nextInt();
        if(option==1){
            System.out.println("register as carpenter");
            System.out.print("enter mobile number:");
            int number=scan.nextInt();
            scan.nextLine();
            System.out.print("enter google id:");
            String mailid=scan.nextLine();
            System.out.print("years of experience:");
            int experience=scan.nextInt();
            scan.nextLine();
            System.out.print("Name:");
            String name=scan.nextLine();
            System.out.print("enter your age:");
            int age=scan.nextInt();
            scan.nextLine();
            System.out.print("city:");
            String city=scan.nextLine();
        }
        if(option==2)
        {
            System.out.println("register to get a service");
            System.out.print("enter mobile number:");
            int number=scan.nextInt();
            scan.nextLine();
            System.out.print("enter google id:");
            String mailid=scan.nextLine();
            System.out.print("city:");
            String city=scan.nextLine();

        }
        if(option==3)
        { 
        System.out.println("exit");
        }
        else
        {
        System.out.println("invalid");

        }
    }
}