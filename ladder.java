public class ladder {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("enter your mark:");
        int mark = sc.nextInt();
        if (mark >= 90 && mark <= 100) {
            System.out.println("A+");
        } else if (mark >= 80 && mark < 90){
            System.out.println("A");
        } else if (mark >= 70 && mark < 80){
            System.out.println("B");
        } else if (mark >= 60 && mark < 70){
            System.out.println("C");
        } else {
            System.out.println("Fail");
        }
    }
    
}
