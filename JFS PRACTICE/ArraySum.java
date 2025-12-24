import java.util.Scanner;
public class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int input[] = new int[n];
        int output[] = new int[n];
        System.out.println("Enter N numbers: ");
        for(int i=0;i<n;i++){
            input[1] = sc.nextInt();
            int sum =0;
            int d = 0;
            int t =input[i];
            while(t>0){
                d = t%10;
                output[i] = output[i] + d;
                t = t/10;
            }
        }
        System.out.println("Sum of digits are: ");
        for (int j=0;j<n;j++){
            System.out.println("Sum of digits of "+input[j]+" is: "+output[j]);
        }

       
    }
}
