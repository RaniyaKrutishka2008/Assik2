package pacet;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Group group = new Group("SE-2299");

        while(true){
            System.out.println("""
1) Add student
2) Show students
3) Find student
4) Remove student
5) Sort by GPA
0) Exit
""");
            int c = in.nextInt();

            if(c==1){
                System.out.print("Name: ");
                String n=in.next();
                System.out.print("Surname: ");
                String s=in.next();
                System.out.print("GPA: ");
                double g=in.nextDouble();
                group.enroll(new Student(n,s,g));
            }
            else if(c==2){
                for(Student s:group.getStudents()) System.out.println(s);
            }
            else if(c==3){
                System.out.print("ID: ");
                System.out.println(group.find(in.nextInt()));
            }
            else if(c==4){
                System.out.print("ID: ");
                System.out.println(group.remove(in.nextInt())?"Removed":"Not found");
            }
            else if(c==5){
                group.sortByGpa();
                System.out.println("Sorted!");
            }
            else if(c==0) break;
        }
    }
}



