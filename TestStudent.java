import java.util.Scanner;

public class TestStudent 
{
    
    public static void main(String[] args) 
    {
        
        Scanner sc  = new Scanner(System.in);

        StudentService ss = new StudentService();
        while(true)
        {

            System.out.println("""
                    Enter your choice.
                    1.Add.
                    2.Display.
                    3.Update.
                    4.Delete.
                    5.Exite.
                    """);
            int ch = sc.nextInt();
            switch (ch) 
            {
                case 1:
                    ss.add();
                    break;
                case 2:
                    ss.display();
                    break;
                case 3:
                    ss.Update();
                    break;
                case 4:
                    ss.delete();
                case 5:
                    System.exit(0);
            
                default:
                    break;
            }
        }
        
    }
}
