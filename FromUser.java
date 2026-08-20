import java.util.Scanner;

public class FromUser {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no of Rows : ");
        
        int row = sc.nextInt();

        System.out.print("Enter no of Columns : ");
        
        int column = sc.nextInt();

        int[][] numbers = new int[row][column];

        System.out.println("Enter Numbers : ");

        
        for (int i = 0; i < row; i++) {
            
            for (int j = 0; j < column; j++) {
                
                numbers[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nMatrix:");

        
        for (int i = 0; i < row; i++) {
            
            for (int j = 0; j < column; j++) {
                
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }

        
    }
}
