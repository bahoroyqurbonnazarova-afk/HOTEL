package uz.pdp.modul;

public class Suite extends Room{
    private int roomCount;
    private double areaInSqm;
    private boolean hasKitchen;

    public Suite(double floorNumber, int id, boolean isAvailable,
                 Integer pricePerNight, double areaInSqm,
                 boolean hasKitchen, int roomCount) {
        super(floorNumber, id, isAvailable, pricePerNight);
        this.areaInSqm = areaInSqm;
        this.hasKitchen = hasKitchen;
        this.roomCount = roomCount;
    }

    public void setAreaInSqm(double areaInSqm) {
        this.areaInSqm = areaInSqm;
    }

    public void setHasKitchen(boolean hasKitchen) {
        this.hasKitchen = hasKitchen;
    }

    public void setRoomCount(int roomCount) {
        this.roomCount = roomCount;
    }

    public double getAreaInSqm() {
        return areaInSqm;
    }

    public boolean isHasKitchen() {
        return hasKitchen;
    }

    public int getRoomCount() {
        return roomCount;
    }

    @Override
    public String toString() {
        return "Suite{" +
                "areaInSqm=" + areaInSqm +
                ", roomCount=" + roomCount +
                ", hasKitchen=" + hasKitchen +
                '}';
    }
}
