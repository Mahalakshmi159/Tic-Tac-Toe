import java.util.Scanner;

public class UC3 {

    public static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        int slot;

        while (true) {
            System.out.print("Enter a slot (1-9): ");
            slot = sc.nextInt();

            if (slot >= 1 && slot <= 9) {
                return slot;
            } else {
                System.out.println("Invalid input! pls enter btw 1 and 9.");
            }
        }
    }

    public static void main(String[] args) {

        int userSlot = getUserSlot();

        System.out.println("You selected slot: " + userSlot);
    }
}
