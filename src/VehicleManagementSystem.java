import java.util.ArrayList;

abstract class Vehicle {
    protected String nama;
    protected double hargaPerHari;
    protected boolean available = true;

    public Vehicle(String nama, double hargaPerHari) {
        this.nama = nama;
        this.hargaPerHari = hargaPerHari;
    }

    public String getNama() { return nama; }
    public double getHarga() { return hargaPerHari; }
    public boolean isAvailable() { return available; }
    public void setMaintenance(boolean status) { available = !status; }

    public abstract String getType();

    public void display() {
        System.out.println(getType() + " - " + nama +
                ", Harga/hari: Rp " + String.format("%,.0f", hargaPerHari) +
                ", Status: " + (available ? "Tersedia" : "Maintenance"));
    }
}

class Car extends Vehicle {
    public Car(String nama, double hargaPerHari) {
        super(nama, hargaPerHari);
    }
    @Override
    public String getType() { return "Mobil"; }
}

class Motorcycle extends Vehicle {
    private String jenis;
    public Motorcycle(String nama, double hargaPerHari, String jenis) {
        super(nama, hargaPerHari);
        this.jenis = jenis;
    }
    public String getJenis() { return jenis; }
    @Override
    public String getType() { return "Motor (" + jenis + ")"; }
}

class Rental {
    private Vehicle vehicle;
    private String customer;
    private int durasi;
    private double totalBiaya;

    public Rental(Vehicle v, String c, int d) {
        vehicle = v;
        customer = c;
        durasi = d;
        totalBiaya = v.getHarga() * d;
    }

    public double getTotalBiaya() { return totalBiaya; }
    public Vehicle getVehicle() { return vehicle; }

    public void printInvoice() {
        System.out.println("Rental untuk: " + customer);
        System.out.println("Kendaraan: " + vehicle.getNama() + " (" + vehicle.getType() + ")");
        System.out.println("Durasi: " + durasi + " hari");
        System.out.println("Biaya per hari: Rp " + String.format("%,.0f", vehicle.getHarga()));
        System.out.println("Total biaya: Rp " + String.format("%,.0f", totalBiaya));
        System.out.println();
    }
}

public class VehicleManagementSystem {
    public static void main(String[] args) {

        System.out.println("=== VEHICLE RENTAL MANAGEMENT SYSTEM ===\n");

        ArrayList<Vehicle> fleet = new ArrayList<>();
        ArrayList<Rental> rentals = new ArrayList<>();

        // Latihan 1: Create vehicle fleet
        fleet.add(new Car("Toyota Avanza", 300_000));
        fleet.add(new Car("Honda Jazz", 350_000));
        fleet.add(new Car("Suzuki Ertiga", 280_000));
        fleet.add(new Motorcycle("Honda Beat", 100_000, "matic"));
        fleet.add(new Motorcycle("Yamaha NMAX", 150_000, "matic"));

        System.out.println("Fleet created: " + fleet.size() + " vehicles\n");

        // Latihan 2: Display all vehicles
        System.out.println("=== LIST KENDARAAN ===");
        fleet.forEach(Vehicle::display);
        System.out.println();

        // Latihan 3: Rent a vehicle
        Rental r1 = new Rental(fleet.get(0), "Andi", 3);
        rentals.add(r1);
        System.out.println("=== DETAIL RENTAL ===");
        r1.printInvoice();

        // Latihan 4: Monthly revenue
        rentals.add(new Rental(fleet.get(1), "Budi", 10));
        rentals.add(new Rental(fleet.get(3), "Dewi", 15));

        double totalRevenue = rentals.stream().mapToDouble(Rental::getTotalBiaya).sum();
        System.out.println("Total revenue bulan ini: Rp " + String.format("%,.0f", totalRevenue) + "\n");

        // Latihan 5: Maintenance
        fleet.get(1).setMaintenance(true);
        fleet.get(4).setMaintenance(true);

        long available = fleet.stream().filter(Vehicle::isAvailable).count();
        long maintenance = fleet.size() - available;

        System.out.println("Available vehicles: " + available);
        System.out.println("Under maintenance: " + maintenance + "\n");

        // Latihan 6: Find vehicles by criteria
        long murah = fleet.stream()
                .filter(v -> v instanceof Car && v.getHarga() < 350_000)
                .count();

        long matic = fleet.stream()
                .filter(v -> v instanceof Motorcycle && ((Motorcycle) v).getJenis().equals("matic"))
                .count();

        System.out.println("Found " + murah + " Mobil sesuai kriteria");
        System.out.println("Found " + matic + " Motor matic\n");

        // Latihan 7: Rental Report
        long mobilCount = rentals.stream().filter(r -> r.getVehicle() instanceof Car).count();
        long motorCount = rentals.stream().filter(r -> r.getVehicle() instanceof Motorcycle).count();

        double mobilRevenue = rentals.stream()
                .filter(r -> r.getVehicle() instanceof Car)
                .mapToDouble(Rental::getTotalBiaya)
                .sum();

        double motorRevenue = rentals.stream()
                .filter(r -> r.getVehicle() instanceof Motorcycle)
                .mapToDouble(Rental::getTotalBiaya)
                .sum();

        System.out.println("=== RENTAL REPORT ===");
        System.out.println("Mobil: " + mobilCount + " rentals, Rp " + String.format("%,.0f", mobilRevenue));
        System.out.println("Motor: " + motorCount + " rentals, Rp " + String.format("%,.0f", motorRevenue));
        System.out.println("Total: Rp " + String.format("%,.0f", totalRevenue));
    }
}
