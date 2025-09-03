import java.util.Scanner;

public class complementOfBase10Integer {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(complement(n));
    }
    public static int deciToBin(int n){
        int res=0;
        int mul=1;
        while(n>0){
            int rem=n%2;
            res=res+rem*mul;
            mul=mul*10;
            n=n/2;

        }
        return res;
    }
    public static int countNoOfDigits(int res){
        int count=0;
        while(res>0){
            res=res/10;
            count++;

        }
        return count;
    }
    public static int complement(int n){
        if (n == 0) return 1;
        int temp = n;
        int bits = 0;
        while (temp > 0) {
            bits++;
            temp /= 2;
        }
        int mask = (int)Math.pow(2, bits) - 1;
        return mask - n;
    }
}
