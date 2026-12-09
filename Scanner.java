public class Scanner {
    public static void main(String[] args){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter your name:");
        String name = sc.nextLine();
        System.out.println(name);

        java.util.Scanner sy = new java.util.Scanner(System.in);
        System.out.print("Enter your Favorite_Colour:");
        int age = sy.nextInt();
        System.out.println(age);

        java.util.Scanner sr = new java.util.Scanner(System.in);
        System.out.print("Enter your Favorite_Food:");
        int marks = sr.nextInt();
        System.out.println(marks);
        sc.close();
}
    
}
