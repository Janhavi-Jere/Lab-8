/**
 * This class calculates cost of carpeting a room.
 *
 * @author Janhavi Jere
 * @since 11/16/2025
 * @version v1.0
 */
public class CarpetCost {
    private RoomSize room;
    private double costPerSqFt;
    /**
     * @param room the RoomSize object
     * @param costPerSqFt the cost per square foot
     */
    public CarpetCost(RoomSize room, double costPerSqFt) {
        this.room = room;
        this.costPerSqFt = costPerSqFt;
    }

    
    /**
     * @return the total cost
     */
    public double getTotalCost() {
        return room.getArea() * costPerSqFt;
    }
    
    /**
     * @return the cost per sq ft of carpet
     */
    public double getCostPerSqFt() {
    return costPerSqFt;
    }

    public void printDetails() {
        System.out.println("Room Name: " + room.getRoomName());
        System.out.println("Length: " + room.getLength());
        System.out.println("Width: " + room.getWidth());
        System.out.println("Area: " + room.getArea());
        System.out.println("The cost per sq ft is: $" + costPerSqFt);
        System.out.println("The total cost is: $" + getTotalCost());
    }
}
