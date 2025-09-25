package model;

public class Room {

    public int floor;
    public int roomNumber;
    public double price;

    public Room(int floor, int roomNumber, double price) {
        this.floor = floor;
        this.roomNumber = roomNumber;
        this.price = price;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


}
