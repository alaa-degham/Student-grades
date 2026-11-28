import java.util.Scanner;
public class StudentGrade {

    public static void menu(){
        System.out.println("display the below menu");
        System.out.println("1. show all student names");
        System.out.println("2. show all student grade in each subject");
        System.out.println("3. search student by name");
        System.out.println("4. Count passe students");
        System.out.println("0. Exit");
    }
    public static void showAllNames(String[]names){
        System.out.println("the names of students ");
        for(int i=0 ;i< names.length ;i++){
            System.out.print("name of student"+(i+1)+"  "+names[i]+"    ");
        }

    }
    public static void studentGrade( String[]names , double [][]grades){
        for(int i=0 ;i<names.length ;i++){
            System.out.println("the grade of the student"+ names[i]);
            for(int j= 0 ;j<grades[i].length;j++){
                System.out.println("sub"+ (j+1)+"="+grades[i][j]);

            }
        }

    }
    public static void searchStudent(String[]names , double [][]grades){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter student name that you wont to search ");
        String name= scan.next();
        boolean found= false;
        for(int i=0 ;i< names.length;i++){
            if(names[i].equals(name)) {
                System.out.println("the student is founded");
                for (int j = 0; j < grades[i].length; j++) {
                    System.out.println("the grade of student :" + grades[i][j]);
                }

                System.out.println();
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("the student is not founded");

        }

    }
    public static void passStudents(String[]names , double [][]grades){
        int count=0;
        for(int i=0 ;i< names.length ;i++){
            double sum =0;
            for(int j=0 ;j< grades[i].length;j++){
                sum+=grades[i][j];
            }
            double avg=sum/grades[i].length;
            if(avg>=50){
                count++;
            }

        }
        System.out.println("total passed students"+count);
    }
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("pleas enter the number of student");
        int n =scan.nextInt();
        String []names=new String[n];
        System.out.println("enter the name of students");
        for(int i=0;i<n ;i++ ){
            names[i]= scan.next();
        }
        System.out.println("enter the number of sub");

        int m = scan.nextInt();
        double [][]grades=new double[n][m];
        for(int i =0 ; i<n ;i++){
            System.out.println("enter grade for name "+names[i]);
            for (int j=0 ;j<m ;j++){
                double grade;
                do{
                    grade= scan.nextDouble();
                    if(grade<0|| grade>100){
                        System.out.println(" invalid grade");
                    }
                }while(grade<0 || grade>100);
                grades[i][j]=grade;

            }
        }

        int choice;
        do{
            System.out.println("pleas enter your choice");
           choice = scan.nextInt();
           menu();
           switch(choice){
               case 1:{
                   showAllNames(names);
                   break;
               }
               case 2:{
                   studentGrade(names,grades);
                   break;
               }
               case 3:{
                   searchStudent(names, grades);
                   break;

               }
               case 4:{
                   passStudents(names,grades);
                   break;
               }
               case 0:
               {
                   System.out.println("thank you ");
                   break;
               }
               default:
                   System.out.println("invalid choice");

           }
        }while(choice !=0);



}
}
