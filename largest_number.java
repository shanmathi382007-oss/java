public class largest_number {
    public static void main(String[] args){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter a number:");
        int num1 = sc.nextInt();
        System.out.print("Enter a number:");
        int num2 = sc.nextInt();        
        if (num1 > num2){
            System.out.println("The largest number is: " + num1);
        } else if (num2 > num1){
            System.out.println("The smallest number is:" + num2);
        } else {
            System.out.println("Both input are equal");

        }   }
    
}
