package dsa.recursion;

public class Level1 {

    public static void main(String[] args) {
        System.out.println("Level 1 of recursion");
        print1toN(10);
        System.out.println('\n');
        printNto1(10);
        System.out.println("\n" + factorial(5));
        System.out.println(sumOfDigits(125));
        reverseNumber(12587,4);
        System.out.println(reversedNum);
        System.out.println(isPalindrome("()()",0,3));
        System.out.println(stepToZero(7,0));

    }

    static void printNto1(int N) {
        if (N == 0) {
            return;
        }

        System.out.print(N + " ");
        printNto1(N - 1);
    }

    static void print1toN(int N) {
        if (N == 0) {
            return;
        }

        print1toN(N - 1);
        System.out.print(N + " ");
    }

    static int factorial(int N) {

        if (N == 0)
            return 1;

        return N * factorial(N - 1);
    }

    static int sumOfDigits(int N) {

        if (N == 0)
            return 0;

        int lastDigit = N % 10;
        return lastDigit + sumOfDigits(N / 10);
    }

    static int reversedNum=0;
    static void reverseNumber(int N, int digits) { 

        if(N==0) return;

        reverseNumber(N/10, digits-1);
        reversedNum = reversedNum + (int)(Math.pow(10, digits) * (N%10));
    }

    static boolean isPalindrome(String s,int startIdx, int endIdx) { 

        if(startIdx >= endIdx) return true;

        if(s.toLowerCase().charAt(startIdx) != s.toLowerCase().charAt(endIdx)) { 
            return false;
        }

        return isPalindrome(s, startIdx+1, endIdx-1);
    }

    static int stepToZero(int n ,int count) {

        if(n==0) return count;

        if((n&1) == 1) {
            return stepToZero(n-1, count+1);
        }
        else{
            return stepToZero(n/2, count+1);
        }
     } 

}