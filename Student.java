import java.util.Scanner;
public class Student{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);

        int roll_no;
        String name;
        float marks;

        System.out.print("enter a Roll Number:");
        roll_no=sc.nextInt();

        System.out.print("Enter a student name:");
        name=sc.next();

        System.out.print("Enter marks:");
        marks=sc.nextFloat();

        System.out.println("Student Details...");
        System.out.println("Student Roll No :"+roll_no);
        System.out.println("Student Name :"+name);
        System.out.println("Student Marks :"+marks);

        sc.close();
    }
}