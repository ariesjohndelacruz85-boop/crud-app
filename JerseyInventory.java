import java.util.ArrayList;
import java.util.Scanner;

public class JerseyInventory {

    private static final ArrayList<Jersey> stock = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        runMenu();
    }

    private static void runMenu() {
        while (true) {
            printMenu();
            int choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> addJersey();
                case 2 -> updateJersey();
                case 3 -> viewJerseys();
                case 4 -> archiveJersey();
                case 5 -> {
                    System.out.println("Program is done!");	
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- BASKETBALL JERSEY INVENTORY ---");
        System.out.println("1. Add Jersey");
        System.out.println("2. Update Jersey");
        System.out.println("3. View Jerseys");
        System.out.println("4. Archive Jersey");
        System.out.println("5. Exit");
    }

    private static void addJersey() {
        System.out.print("Team Name: ");
        String team = scanner.nextLine().trim();

        if (team.isEmpty()) {
            System.out.println("Team name cannot be empty.");
            return;
        }

        String size = readSize();

        double price = readDouble("Price: ");
        int qty = readInt("Stock Quantity: ");

        stock.add(new Jersey(team, size, price, qty));
        System.out.println("Jersey added successfully.");
    }

    private static void viewJerseys() {
        System.out.println("\n--- AVAILABLE JERSEYS ---");

        boolean hasItems = false;
        for (Jersey jersey : stock) {
            if (!jersey.isArchived()) {
                System.out.println(jersey);
                hasItems = true;
            }
        }

        if (!hasItems) {
            System.out.println("No jerseys available.");
        }
    }

    private static void updateJersey() {
        int id = readInt("Enter Jersey ID to update: ");

        Jersey jersey = findJerseyById(id);
        if (jersey == null || jersey.isArchived()) {
            System.out.println("Jersey not found.");
            return;
        }

        System.out.println("""
            1. Team Name
            2. Size
            3. Price
            4. Quantity
            """);

        int choice = readInt("Select field to update: ");

        switch (choice) {
            case 1 -> {
                System.out.print("New Team Name: ");
                jersey.setTeam(scanner.nextLine());
            }
            case 2 -> {
                System.out.print("New Size: ");
                jersey.setSize(readSize());
            }
            case 3 -> jersey.setPrice(readDouble("New Price: "));
            case 4 -> jersey.setQty(readInt("New Quantity: "));
            default -> {
                System.out.println("Invalid option.");
                return;
            }
        }

        System.out.println("Jersey updated successfully.");
    }

    private static void archiveJersey() {
        int id = readInt("Enter Jersey ID to archive: ");

        Jersey jersey = findJerseyById(id);
        if (jersey == null) {
            System.out.println("Jersey not found.");
            return;
        }

        jersey.setArchived(true);
        System.out.println("Jersey archived successfully.");
    }

    private static Jersey findJerseyById(int id) {
        for (Jersey jersey : stock) {
            if (jersey.getId() == id) {
                return jersey;
            }
        }
        return null;
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
	private static String readSize() {
    while (true) {
        System.out.print("Size (S/M/L/XL): ");
        String size = scanner.nextLine().trim().toUpperCase();

        if (size.equals("S") || size.equals("M") || size.equals("L") || size.equals("XL")) {
            return size;
        }

        System.out.println("Invalid size. Please choose only S, M, L, or XL.");
    }
}

    private static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid decimal number.");
            }
        }
    }
}

class Jersey{
	private static int idCounter = 1;
	
	private final int id;
	private String team;
	private String size;
	private double price;
	private int quantity;
	private boolean archived;
	
	public Jersey(String team, String size, double price, int quantity){
		this.id = idCounter++;
		this.team = team;
		this.size = size;
		this.price = price;
		this.quantity = quantity;
		this.archived = false;
	}
	public int getId(){
		return id;
	}
	public String getTeam(){
		return team;
	}
	public void setTeam(String team){
		this.team = team;
	}
	public String getSize(){
		return size;
	}
	public void setSize(String size){
		this.size = size;
	}
	public double getPrice(){
		return price;
	}
	public void setPrice(double price){
		this.price = price;
	}
	public int getQty(){
		return quantity;
	}
	public void setQty(int quantity){
		this.quantity = quantity;
	}
	public boolean isArchived(){
		return archived;
	}
	public void setArchived(boolean archived){
		this.archived = archived;
	}
	
	@Override
	public String toString(){
		return String.format(
			"ID: %d | Team: %s | Size: %s | Price: %.2f | Qty: %d",
			id, team, size, price, quantity
		);
	}
}