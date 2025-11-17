import java.util.Scanner;
/**
 * This is the demo class for CarpetCost and RoomSize, which will give the output.
 * @author Janhavi Jere
 * @since 11/16/2025
 * @version v1.0
 */
public class CarpetDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Room Name: ");
        String roomName = input.nextLine();
        System.out.print("Enter room length: ");
        double length = input.nextDouble();
        System.out.print("Enter room width: ");
        double width = input.nextDouble();
        System.out.print("Enter cost per square foot: ");
        double costPerSqFt = input.nextDouble();
        input.nextLine();

        RoomSize firstRoom = new RoomSize(roomName, length, width);
        CarpetCost firstCarpet = new CarpetCost(firstRoom, costPerSqFt);

        System.out.println("Room Name: " + firstRoom.getRoomName());
        System.out.println("Length: " + firstRoom.getLength());
        System.out.println("Width: " + firstRoom.getWidth());
        System.out.println("Area: " + firstRoom.getArea());
        System.out.println("The cost per sq ft is: $" + firstCarpet.getCostPerSqFt());
        System.out.println("The total cost is: $" + firstCarpet.getTotalCost());

        System.out.print("Enter Room Name: ");
        roomName = input.nextLine();
        System.out.print("Enter room length: ");
        length = input.nextDouble();
        System.out.print("Enter room width: ");
        width = input.nextDouble();
        System.out.print("Enter cost per square foot: ");
        costPerSqFt = input.nextDouble();

        RoomSize secondRoom = new RoomSize(roomName, length, width);
        CarpetCost secondCarpet = new CarpetCost(secondRoom, costPerSqFt);
        System.out.println("Room Name: " + secondRoom.getRoomName());
        System.out.println("Length: " + secondRoom.getLength());
        System.out.println("Width: " + secondRoom.getWidth());
        System.out.println("Area: " + secondRoom.getArea());
        System.out.println("The cost per sq ft is: $" + secondCarpet.getCostPerSqFt());
        System.out.println("The total cost is: $" + secondCarpet.getTotalCost());
    }
}
