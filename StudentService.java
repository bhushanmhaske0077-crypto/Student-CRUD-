import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;

public class StudentService 
{

    Scanner sc = new Scanner(System.in);
    ArrayList<Students> list = new ArrayList<>();
    int Id = 0;
    //ADD STUDENT DATA
    public void add() 
    {
        System.out.println("Enter the student detaial ");
        System.out.println("Name :");
        String name = sc.next();
        System.out.println("Id ");
        int id = sc.nextInt();
        System.out.println("mob : ");
        String mob = sc.next();
        System.out.println("age :");
        int age = sc.nextInt();
        System.out.println("Marks :");
        float marks = sc.nextFloat();

        list.add(new Students(id, name, mob, age, marks));
        System.out.println("Student data added succesfully ");
    }
    //DISPLAY
    void display() 
    {

        if (list.isEmpty()) 
        {
            System.out.println("No data");
            return;
        }

        for (Students s : list) 
        {
            System.out.println(" ID      : " + s.getId());
            System.out.println(" Name   : " + s.getName());
            System.out.println(" Mobile : " + s.getMob());
            System.out.println(" Age    : " + s.getAge());
        }
    }
    // UPDATE
    void Update() 
    {
        System.out.println("Enter the Id :");
        Id = sc.nextInt();

        boolean found = false;
        for (Students s : list) 
        {
            if (s.getId() == Id) 
            {
                System.out.println("Enter the student detaial ");
                System.out.println("Enter the student detaial ");
                System.out.println("Name :");
                s.setName(sc.next());
                System.out.println("mob : ");
                s.setMob(sc.next());
                System.out.println("age :");
                s.setAge(sc.nextInt());
                System.out.println("Marks :");
                s.setMarks(sc.nextFloat());
                found = true;
                System.out.println("Student Updated ");
                break;
            }
            if (!found) 
            {
                System.out.println("Student not found ");
            }
        }
    }

    // DELETE
    public void delete() 
    {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Iterator<Students> it = list.iterator();
        boolean found = false;

        while (it.hasNext()) 
        {
            Students s = it.next();
            if (s.getId() == id) 
            {
                it.remove();
                found = true;
                System.out.println("Student Deleted");
                break;
            }
        }

        if (!found) 
        {
            System.out.println("Student not found");
        }
    }

}