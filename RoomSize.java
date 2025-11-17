/**
 * This class represents the width and length of the room and computes things like area.
 *
 * @author Janhavi Jere
 * @since 11/16/2025
 * @version v1.0
 */

public class RoomSize {
    private String roomName;
    private double length;
    private double width;
    /**
     * @param roomName the name of the room
     * @param length the length of the room
     * @param width the width of the room
     */
    public RoomSize(String roomName, double length, double width) {
        this.roomName = roomName;
        this.length = length;
        this.width = width;
    }

    /**
     * @return the room name
     */
    public String getRoomName() {
        return roomName;
    }

    /**
     * @return the length
     */
    public double getLength() {
        return length;
    }

    /**
     * @return the width
     */
    public double getWidth() {
        return width;
    }

    /**
     * @return the area
     */
    public double getArea() {
        return length * width;
    }
}
