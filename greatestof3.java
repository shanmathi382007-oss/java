public class greatestof3 {
    public static void main(String[] args){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter a number:");
        int num1 = sc.nextInt();
        System.out.print("Enter a number:");
        int num2 = sc.nextInt();
        System.out.print("Enter a number:");
        int num3 = sc.nextInt();

        if (num1>num2 && num1>num3){
            System.out.println("The largest number is:" + num1);
        } else if (num2>num1 && num2>num3){
            System.out.println("The largest number is:" +num2);
        } else if (num3>num1 && num3>num2){
            System.out.println("The largest number is:" +num3);
        } else {
            System.out.println("All numbers are equal");

        }


    }
    
}
