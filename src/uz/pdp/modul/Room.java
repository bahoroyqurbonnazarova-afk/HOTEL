package uz.pdp.modul;

public abstract class Room {
    private int id;
    private double floorNumber;
    private Integer pricePerNight;
    private boolean isAvailable;
    public Room(double floorNumber, int id, boolean isAvailable,
                Integer pricePerNight) {
        this.floorNumber = floorNumber;
        this.id = id;
        this.isAvailable = isAvailable;
        this.pricePerNight = pricePerNight;
    }

    public void setFloorNumber(double floorNumber) {
        this.floorNumber = floorNumber;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setPricePerNight(Integer pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public double getFloorNumber() {
        return floorNumber;
    }

    public int getId() {
        return id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public Integer getPricePerNight() {
        return pricePerNight;
    }

    @Override
    public String toString() {
        return "Room{" +
                "floorNumber=" + floorNumber +
                ", id='" + id + '\'' +
                ", pricePerNight=" + pricePerNight +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
