package uz.pdp.modul;

public class StandardRoom extends Room{
    private int bedCount;
    private boolean hasTV;

    public StandardRoom(double floorNumber, int id, boolean isAvailable,
                        Integer pricePerNight, int bedCount, boolean hasTV) {
        super(floorNumber, id, isAvailable, pricePerNight);
        this.bedCount = bedCount;
        this.hasTV = hasTV;
    }




    public int getBedCount() {
        return bedCount;
    }

    public void setBedCount(int bedCount) {
        this.bedCount = bedCount;
    }

    public boolean isHasTV() {
        return hasTV;
    }

    public void setHasTV(boolean hasTV) {
        this.hasTV = hasTV;
    }

    @Override
    public String toString() {
        return "StandardRoom{" +
                "bedCount=" + bedCount +
                ", hasTV=" + hasTV +
                '}';
    }
}
