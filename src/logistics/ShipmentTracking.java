
package logistics;

import java.sql.Timestamp;

public class ShipmentTracking {

    private int trackingId;
    private int shipmentId;
    private String status;
    private String location;
    private String remarks;
    private Timestamp updateAt;

    public ShipmentTracking(int trackingId, int shipmentId,
            String status, String location, String remarks,
            Timestamp updateAt) {

        this.trackingId = trackingId;
        this.shipmentId = shipmentId;
        this.status = status;
        this.location = location;
        this.remarks = remarks;
        this.updateAt = updateAt;
    }

    public int getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(int trackingId) {
        this.trackingId = trackingId;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(int shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Timestamp getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Timestamp updateAt) {
        this.updateAt = updateAt;
    }
}
