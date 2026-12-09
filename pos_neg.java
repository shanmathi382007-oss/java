public class pos_neg {
    public static void main(String[] args){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter a number:");
        int number = sc.nextInt();
        if (number > 0) {
            System.out.println("The number is positive");
        } else if (number < 0) {
                System.out.println("The number is negative");
        } else {
                System.out.println("The number is Zero");
        }
    }
}
