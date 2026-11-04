interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}
class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;
    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}
class TwoWheeler extends VehicleParking implements ParkingCharge {
    
    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }
    public void displayParkingDetails() {
        System.out.println("--- Vehicle Parking Details ---");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("--------------------------------");
    }
}
class FourWheeler extends VehicleParking implements ParkingCharge {
    
    public FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }
    public void displayParkingDetails() {
        System.out.println("--- Vehicle Parking Details ---");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("--------------------------------");
    }
}
public class ParkingManagementSystem {
    public static void main(String[] args) {
        ParkingCharge parkingRef;
        parkingRef = new TwoWheeler("MH-12-AB-1234", 5);
        parkingRef.displayParkingDetails();
        parkingRef = new FourWheeler("DL-03-XY-9876", 4);
        parkingRef.displayParkingDetails();
    }
}
