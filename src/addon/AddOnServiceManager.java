package addon;
import java.util.*;
public class AddOnServiceManager {
    // reservationId -> list of services
    private Map<String, List<AddOnService>> reservationServices;
    public AddOnServiceManager() {
        reservationServices = new HashMap<>();
    }
    // attach service to reservation
    public void addService(String reservationId, AddOnService service) {
        reservationServices
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);
        System.out.println(service.getName() + " added to reservation " + reservationId);
    }
    // calculate total service cost
    public double calculateTotalCost(String reservationId) {
        List<AddOnService> services = reservationServices.get(reservationId);
        if (services == null)
            return 0;
        double total = 0;
        for (AddOnService s : services) {
            total += s.getPrice();
        }
        return total;
    }
    // display services
    public void displayServices(String reservationId) {
        List<AddOnService> services = reservationServices.get(reservationId);
        if (services == null) {
            System.out.println("No services selected.");
            return;
        }
        System.out.println("Services for reservation " + reservationId + ":");
        for (AddOnService s : services) {
            System.out.println("- " + s.getName() + " ($" + s.getPrice() + ")");
        }
    }
}