import java.util.Scanner;

public class BusTicket {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance travelled (in km): ");
        int distance = input.nextInt();

        int fare = 0;

        if (distance <= 0)
            fare = 0;
        else if (distance <= 10)
            fare = 80;
        else if (distance <= 20)
            fare = 80 + (distance - 10) * 6;
        else if (distance <= 30)
            fare = 80 + 60 + (distance - 20) * 5;
        else
            fare = 80 + 60 + 50 + (distance - 30) * 4;

        System.out.println("Total Fare: ₹" + fare);

        input.close();
    }
}