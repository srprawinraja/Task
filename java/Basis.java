import java.util.*;
public class Basis{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first number");
        int m = sc.nextInt();
        System.out.println("enter the second number");
        int n = sc.nextInt();
        System.out.println("choose operation");
        System.out.println("1) addition");
        System.out.println("2) subtraction");
        System.out.println("3) multiplication");
        System.out.println("4) division");
        int choice = sc.nextInt();
        if(choice == 1){
            System.out.println(m+n);
        } else if(choice == 2){
            System.out.println(m-n);
        } else if(choice == 3){
            System.out.println(m*n);
        } else {
            System.out.println(m/n);
        }

    }
}