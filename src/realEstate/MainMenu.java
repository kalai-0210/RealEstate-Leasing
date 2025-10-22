package realEstate;

import java.util.*;
import java.time.LocalDate;

public class MainMenu {
    static Scanner sc = new Scanner(System.in);
    static List<Property> properties = new ArrayList<>();
    static List<Unit> units = new ArrayList<>();
    static List<Tenant> tenants = new ArrayList<>();
    static List<Lease> leases = new ArrayList<>();
    static List<RentInvoice> invoices = new ArrayList<>();
    static List<MaintenanceRequest> requests = new ArrayList<>();
    static int idCounter = 1;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Real Estate Leasing & Rent System ---");
            System.out.println("1. Add Property\n2. Add Unit\n3. Add Tenant\n4. Create Lease");
            System.out.println("5. Generate Invoice\n6. Record Payment\n7. Log Maintenance");
            System.out.println("8. Display Units\n9. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addProperty();
                case 2 -> addUnit();
                case 3 -> addTenant();
                case 4 -> createLease();
                case 5 -> generateInvoice();
                case 6 -> recordPayment();
                case 7 -> logMaintenance();
                case 8 -> displayUnits();
                case 9 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 9);
    }

    static void addProperty() {
        System.out.print("Enter Property Name: ");
        String name = sc.next();
        System.out.print("Enter Address: ");
        String addr = sc.next();
        Property p = new Property(idCounter++, name, addr);
        properties.add(p);
        System.out.println("Property Added!");
    }

    static void addUnit() {
        if (properties.isEmpty()) { System.out.println("Add property first!"); return; }
        System.out.print("Enter Property ID: ");
        int pid = sc.nextInt();
        Property prop = properties.stream().filter(p -> p.getPropertyId() == pid).findFirst().orElse(null);
        if (prop == null) { System.out.println("Invalid Property ID!"); return; }
        Unit u = new Unit(idCounter++, prop);
        units.add(u);
        System.out.println("Unit Added!");
    }

    static void addTenant() {
        System.out.print("Enter Tenant Name: ");
        String name = sc.next();
        System.out.print("Enter Phone: ");
        String phone = sc.next();
        Tenant t = new Tenant(idCounter++, name, phone);
        tenants.add(t);
        System.out.println("Tenant Added!");
    }

    static void createLease() {
        System.out.print("Enter Unit ID: ");
        int uid = sc.nextInt();
        Unit unit = units.stream().filter(u -> u.getUnitId() == uid).findFirst().orElse(null);
        if (unit == null || !unit.isVacant()) { System.out.println("Invalid or Occupied Unit!"); return; }

        System.out.print("Enter Tenant ID: ");
        int tid = sc.nextInt();
        Tenant tenant = tenants.stream().filter(t -> t.getTenantId() == tid).findFirst().orElse(null);
        if (tenant == null) { System.out.println("Invalid Tenant!"); return; }

        System.out.print("Enter Rent Amount: ");
        double rent = sc.nextDouble();
        Lease l = new Lease(idCounter++, unit, tenant, LocalDate.now(), LocalDate.now().plusMonths(12), rent);
        leases.add(l);
        System.out.println("Lease Created!");
    }

    static void generateInvoice() {
        if (leases.isEmpty()) { System.out.println("No leases found!"); return; }
        System.out.print("Enter Lease ID: ");
        int lid = sc.nextInt();
        Lease lease = leases.stream().filter(l -> l.getLeaseId() == lid).findFirst().orElse(null);
        if (lease == null) { System.out.println("Invalid Lease ID!"); return; }

        System.out.print("Late Payment? (true/false): ");
        boolean late = sc.nextBoolean();
        RentInvoice ri = new RentInvoice(idCounter++, lease, late);
        invoices.add(ri);
        System.out.println("Invoice Generated: " + ri);
    }

    static void recordPayment() {
        System.out.print("Enter Invoice ID: ");
        int iid = sc.nextInt();
        RentInvoice ri = invoices.stream().filter(i -> i.toString().contains("Invoice ID: " + iid)).findFirst().orElse(null);
        if (ri == null) { System.out.println("Invalid Invoice!"); return; }
        System.out.print("Enter Payment Amount: ");
        double amt = sc.nextDouble();
        Payment p = new Payment(idCounter++, ri, amt);
        System.out.println("Payment Recorded!");
    }

    static void logMaintenance() {
        System.out.print("Enter Unit ID: ");
        int uid = sc.nextInt();
        Unit unit = units.stream().filter(u -> u.getUnitId() == uid).findFirst().orElse(null);
        if (unit == null) { System.out.println("Invalid Unit!"); return; }

        System.out.print("Enter Tenant ID: ");
        int tid = sc.nextInt();
        Tenant tenant = tenants.stream().filter(t -> t.getTenantId() == tid).findFirst().orElse(null);
        if (tenant == null) { System.out.println("Invalid Tenant!"); return; }

        System.out.print("Enter Issue Description: ");
        String issue = sc.next();
        MaintenanceRequest mr = new MaintenanceRequest(idCounter++, unit, tenant, issue);
        requests.add(mr);
        System.out.println("Maintenance Request Logged: " + mr);
    }

    static void displayUnits() {
        if (units.isEmpty()) System.out.println("No Units Found!");
        else units.forEach(System.out::println);
    }
}
