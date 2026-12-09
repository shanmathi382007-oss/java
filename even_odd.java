public class even_odd {
    public static void main(String[] args){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter a number:");
        int number = sc.nextInt();
        String result = (number >= 35) ? "Pass" : "Fail";
        System.out.println(result);
    }
}
