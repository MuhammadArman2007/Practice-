import java.util.Scanner;

public class NestedCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int empId=sc.nextInt();
        switch (empId){
            case 1:
                System.out.println("kunal");
                break;
            case 2:
                System.out.println("arman");
                break;
            case 3:
                System.out.println("department");
                String department=sc.next();
                switch (department){
                    case "IT":
                        System.out.println("IT department");
                        break;
                    case "CS":
                        System.out.println("CS department");
                    default:
                        System.out.println("enter valid department");
                }
                break;
            default:
                System.out.println("enter valid empId");
        }

    }
}
