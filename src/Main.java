import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        // Creating object for Scanner
        Scanner readInput = new Scanner(System.in);
        int len = readInput.nextInt();

        //For loop for rows each rows
        for (int i = 1; i <= len; i++) {
            //Nested for loop  for printing space.
            for (int j = len; j >= i; j--) {
                System.out.print("  ");
            }
            //Nested for loop for printing stars.
            for (int m = 1; i * 2 - 1 >= m; m++) {
                if (m == 1 || m == i * 2 - 1 || i == len ){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            // Print line to move to the next line
            System.out.println();
        }
        for (int i = 1; i <= len; i++) {
            System.out.print(" ");
            for (int j = 1; j <= len * 2 - 1; j++) {

                if ( j == len * 2 - 1 || i == len || j == 1) {

                    System.out.print(" *");
                } else if (i >= len/2) {
                    if ( j == len - 1 || j == len + 1 || (i == len/2 && j == len) ){
//                        if (j == len ){System.out.print(" *");break;}
                        System.out.print(" *");
                    } else {
                        System.out.print("  ");
                    }

//                    } else if (i == len/2){
//                    if (j == len) {
//                        System.out.print(" * ");
//                    }
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();

        }
    }
}
