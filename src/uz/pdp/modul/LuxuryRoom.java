package uz.pdp.modul;

public class LuxuryRoom extends Room {
    private boolean hasJacuzzi;
    private boolean hasMiniBar;
     private String viewType;

    public LuxuryRoom(double floorNumber, int id, boolean isAvailable, Integer pricePerNight,
                      boolean hasJacuzzi, boolean hasMiniBar, String viewType) {
        super(floorNumber, id, isAvailable, pricePerNight);
        this.hasJacuzzi = hasJacuzzi;
        this.hasMiniBar = hasMiniBar;
        this.viewType = viewType;
    }

    public boolean isHasJacuzzi() {
        return hasJacuzzi;
    }

    public void setHasJacuzzi(boolean hasJacuzzi) {
        this.hasJacuzzi = hasJacuzzi;
    }

    public boolean isHasMiniBar() {
        return hasMiniBar;
    }

    public void setHasMiniBar(boolean hasMiniBar) {
        this.hasMiniBar = hasMiniBar;
    }

    public String getViewType() {
        return viewType;
    }

    public void setViewType(String viewType) {
        this.viewType = viewType;
    }

    @Override
    public String toString() {
        return "LuxuryRoom{" +
                "hasJacuzzi=" + hasJacuzzi +
                ", hasMiniBar=" + hasMiniBar +
                ", viewType='" + viewType + '\'' +
                '}';
    }
}
