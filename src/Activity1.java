import java.util.Scanner;

public class Activity1 {
    Scanner sc = new Scanner(System.in);

        public void userGreetings(){
            System.out.println("Enter name:");
            String name = sc.nextLine();
            System.out.print("Enter birth year: ");
            int byear = sc.nextInt();
            System.out.println(" Enter gender: ");
            String gender = sc.next();

        System.out.println(" --------------------------------------------");
        System.out.print("Hello "+name+" ! Welcome to java");
        System.out.print(" You were born in "+byear+" and your gender is "+gender);
        System.out.print("-----------------------------------------------");
    }
}
