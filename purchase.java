public class purchase {
    public static void main(String[] args){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter the type:");
        String type = sc.nextLine();
        System.out.print("Enter the amount:");
        double amount = sc.nextDouble();
    if (amount > 5000) {
        if (type.equals("Premium")) {
            System.out.println(" 20% discount");
        } else if (type.equals("Regular")) {
            System.out.println(" 10% discount");
        }
    } else if (amount >= 2000) {
        System.out.println(" 5% discount");
    } else {
        System.out.println(" No discount");
    }
    }

    
}
