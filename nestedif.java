public class nestedif {
    public static void main(String[] args){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter your marks:");
        int marks = sc.nextInt();

        if(marks>=35){
            System.out.println("Pass");
            if(marks>=75){
                System.out.println("Distinction");
            }else {
                System.out.println("Not a Distinction");
            }
        }else{
            System.out.println("Fail");
        }
        sc.close();
    }

}
