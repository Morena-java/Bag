import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List list = new List();
        System.out.println("Enter Favorite Fruit");
        list.item = scanner.nextLine();


        System.out.print("Your fruit is: ");
        System.out.println(list.gradeType);
    

        System.out.println("The Cost is: ");
        System.out.println(list.price);








    }
}