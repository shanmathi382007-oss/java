public class citizenship {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your nationality: ");
        String nationality = sc.nextLine();

        if (age >= 18){
            System.out.println("You are eligible to vote");
            if (nationality.equals("Indian")){
            
                System.out.println("You are eligible for Indian citizenship");
            } else {
                System.out.println("You are not eligible for Indian citizenship");
           
            }
        } else {
            System.out.println("You are not eligible for vote");
            
        }
}
}
