import java.util.Scanner;

public class adsass {

    //TASK 1
    static int sumOfSquares(int n) {
        if (n ==1) return 1;
        return n*n+sumOfSquares(n -1);
    }

    static String buildSquares(int n) {
        if (n==1) return "1^2";
        return buildSquares(n-1) + " + " + n + "^2";
    }
    // Time Complexity: O(n)
    // Explanation: The function calls itself n times (from n to 1).
    // Each call performs a constant amount of work (multiplication and addition).
    // Therefore, total time complexity is O(n).

    //TASK 2

    static int sumArray(int[] arr, int n) {
        if (n==0) return 0;
        return arr[n-1] + sumArray(arr, n-1);
    }
    // Time Complexity: O(n)
    // Explanation: The function processes one element per recursive call.
    // It makes n recursive calls to sum n elements.
    // Each call does constant work, so complexity is O(n).

    //TASK 3
    static int sumPowers(int b, int n) {
        if (n==0) return 1;
        return (int)Math.pow(b, n)+sumPowers(b, n-1);
    }

    static String buildPowers(int b, int n) {
        if (n==0) return b+"^0";
        return buildPowers(b, n-1)+ "+"+b+"^"+n;
    }
    // Time Complexity: O(n)
    // Explanation:
    // The function makes n recursive calls (from n to 0).
    // Each call calculates power and adds it to the result.
    // Since each step takes constant time, total complexity is O(n).

    //TASK 4
    static void reversePrint(int n) {
        if (n==0) return;
        System.out.print((n%10) + " ");
        reversePrint(n/10);
    }
    // Time Complexity: O(n)
    // Explanation: The function processes each digit once.
    // In each recursive call, one digit is removed.
    // Therefore, the number of calls equals number of digits → O(n).

    //MAIN
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        //TASK 1
        int n1=sc.nextInt();
        System.out.println(buildSquares(n1) + " = " + sumOfSquares(n1));

        //TASK 2
        int size= sc.nextInt();
        int[] arr =new int[size];
        for (int i =0; i<size; i++) {
            arr[i]=sc.nextInt();
        }
        int n2=sc.nextInt();
        System.out.println(sumArray(arr, n2));

        //TASK 3
        int b=sc.nextInt();
        int n3 =sc.nextInt();
        System.out.println(buildPowers(b, n3) +"="+sumPowers(b, n3));

        //TASK 4
        int N=sc.nextInt();
        int num=sc.nextInt();
        reversePrint(num);
    }
}