package dto;

public class FuelDTO {
    private double liters;
    private double price;
    private double odometer;

    public FuelDTO() {
    }

    public FuelDTO(double liters, double price, double odometer) {
        this.liters = liters;
        this.price = price;
        this.odometer = odometer;
    }

    public double getLiters() {
        return liters;
    }

    public void setLiters(double liters) {
        this.liters = liters;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getOdometer() {
        return odometer;
    }

    public void setOdometer(double odometer) {
        this.odometer = odometer;
    }

    @Override
    public String toString() {
        return "FuelDTO{" +
                "liters=" + liters +
                ", price=" + price +
                ", odometer=" + odometer +
                '}';
    }
}
