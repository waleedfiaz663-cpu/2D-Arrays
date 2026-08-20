import java.util.Scanner;

public class GradeBook {
    
    public static void main(String[] args){
        
            Scanner Sc=new Scanner(System.in);
            
           int [][] marks=new int[3][3];
           
           System.out.println("Enter Marks of Students : ");
           
           for(int i=0;i<3;i++){
               
               System.out.println("Student"+(i+1));
               
               for(int j=0;j<3;j++){
                   
                   System.out.println("test"+(j+1));
                   
                   marks[i][j] =Sc.nextInt();
               }
            }
             
            System.out.println("\t\tTest1\tTest2\tTest3");
        
           for(int i=0;i<3;i++){
               
               System.out.print(" Student " + (i+1)+"\t");
               
               for(int j=0;j<3;j++){
                   
                   System.out.print(marks[i][j]+"\t");
                   
                }
               
               System.out.println(); 
               
            }
           
           for(int i=0;i<3;i++){
               
              int sum=0;
           
               for(int j=0;j<3;j++){
                   
                   sum=sum+marks[i][j];
                   
               }
                   double average=sum/3.0;
               
                   System.out.println();
                   System.out.println("Average of student " + (i+1) + " = " +average);
            }
    }
}

