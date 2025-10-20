import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

Student student=new Student();

        student.setName(scanner.nextLine());
student.setLastname(scanner.nextLine());
student.setAge(scanner.nextInt());
String [] a={scanner.nextLine(),scanner.nextLine(),scanner.nextLine(),scanner.nextLine()};
student.setCourses(a);

student.getName();
        student.getLastname();
        student.getAge();
        student.getCourses();
        System.out.println("IMY: "+student.getName());
               System.out.println("FAMILIA: "+ student.getLastname() );
        System.out.println("VOZRAST: "+student.getAge());
        System.out.println("UROKI: ");
        for (String ur: student.getCourses()){
            System.out.println(" "+ur);
        }
    }
}