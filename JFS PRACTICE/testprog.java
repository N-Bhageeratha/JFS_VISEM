import java.util.Scanner;

class TestProg{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter binary number: ");
        String bin_s = sc.nextLine();
        int num = Integer.parseInt(bin_s, 2);
        System.out.println("The decimal value of binary " + bin_s + " is: " + num);

        System.out.print("Enter hexadecimal number: ");
        String hex_s = sc.nextLine();
        int num2 = Integer.parseInt(hex_s, 16);
        System.out.println("The decimal value of hexadecimal " + hex_s + " is: " + num2);

        System.out.print("Enter octal number: ");
        String oct_s = sc.nextLine();
        int num3 = Integer.parseInt(oct_s, 8);
        System.out.println("The decimal value of octal " + oct_s + " is: " + num3);

        System.out.print("Enter decimal number: ");
        String dec_s = sc.nextLine();
        int num4 = Integer.parseInt(dec_s);
        System.out.println("The decimal value of string " + dec_s + " is: " + num4);
        
        sc.close();

    }
}