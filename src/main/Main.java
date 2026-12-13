
package main;

import model.Item;
import model.LostItem;
import model.FoundItem;
import model.MatchResult;

import database.LostItemDAO;
import database.FoundItemDAO;

import services.MatchingService;
import utilities.MatchService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // =========================================
    // 1. DATABASE ACCESS OBJECTS
    // =========================================

    static LostItemDAO lostDAO = new LostItemDAO();
    static FoundItemDAO foundDAO = new FoundItemDAO();

    // =========================================
    // 2. STORE DATABASE RECORDS IN MEMORY
    // =========================================

    static ArrayList<LostItem> lostItems = new ArrayList<>();
    static ArrayList<FoundItem> foundItems = new ArrayList<>();

    // =========================================
    // 3. USER INPUT
    // =========================================

    static Scanner sc = new Scanner(System.in);

    // =========================================
    // 4. ID GENERATORS
    // =========================================

    static int lostCounter = 101;
    static int foundCounter = 101;

    // =========================================
    // 5. MAIN METHOD
    // =========================================

    public static void main(String[] args) {

        System.out.println("\nConnecting to MySQL Database...");

        try {

            loadDatabaseRecords();

            lostCounter = getNextId(lostItems, "L");
            foundCounter = getNextId(foundItems, "F");

            System.out.println(
                "Database records loaded successfully!"
            );

        } catch (Exception e) {

            System.out.println("Database initialization failed!");
            e.printStackTrace();

            sc.close();
            return;
        }

        int choice = 0;

        do {

            displayMenu();

            System.out.print("\nEnter your choice: ");

            try {

                choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {

    case 1:
        addLostItem();
        break;

    case 2:
        addFoundItem();
        break;

    case 3:
        viewLostItems();
        break;

    case 4:
        viewFoundItems();
        break;

    case 5:
        runSmartMatching();
        break;

    case 6:
        searchItemById();
        break;

    case 7:
        updateClaimStatus();
        break;

    case 8:
        deleteItem();
        break;

    case 9:
        System.out.println(
            "\nClosing Lost and Found System..."
        );
        break;

    default:
        System.out.println(
            "Invalid choice! Please select 1 to 9."
        );
}

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid number!"
                );
            }

        } while (choice != 9);

        sc.close();

        System.out.println(
            "Thank you for using Lost and Found System!"
        );
    }

    // =========================================
    // 6. DISPLAY MENU
    // =========================================

    public static void displayMenu() {

    System.out.println("\n================================");
    System.out.println("       LOST AND FOUND SYSTEM");
    System.out.println("================================");

    System.out.println("1. Add Lost Product");
    System.out.println("2. Add Found Product");
    System.out.println("3. View Lost Products");
    System.out.println("4. View Found Products");
    System.out.println("5. Smart Matching Engine");
    System.out.println("6. Search Item by ID");
    System.out.println("7. Update Claim Status");
    System.out.println("8. Delete Item");
    System.out.println("9. Exit");
}

    // =========================================
    // 7. LOAD RECORDS FROM MYSQL
    // =========================================

    public static void loadDatabaseRecords() throws Exception {

        lostItems = new ArrayList<>(
            lostDAO.findAll()
        );

        foundItems = new ArrayList<>(
            foundDAO.findAll()
        );
    }

    // =========================================
    // 8. GENERATE NEXT ITEM ID
    // =========================================

    public static int getNextId(
        List<? extends Item> items,
        String prefix
    ) {

        int maximum = 100;

        for (Item item : items) {

            String id = item.getItemId();

            if (id == null || !id.startsWith(prefix)) {
                continue;
            }

            try {

                int number = Integer.parseInt(
                    id.substring(prefix.length())
                );

                if (number > maximum) {
                    maximum = number;
                }

            } catch (NumberFormatException e) {

                System.out.println(
                    "Ignoring invalid ID: " + id
                );
            }
        }

        return maximum + 1;
    }

    // =========================================
    // 9. ADD LOST ITEM
    // =========================================

    public static void addLostItem() {

        System.out.println("\n----- REPORT LOST PRODUCT -----");

        try {

            System.out.print("Enter product name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter category: ");
            String category = sc.nextLine().trim();

            System.out.print("Enter description: ");
            String description = sc.nextLine().trim();

            System.out.print("Enter lost location: ");
            String location = sc.nextLine().trim();

            System.out.print("Enter lost date (YYYY-MM-DD): ");
            String dateInput = sc.nextLine().trim();

            if (name.isEmpty() || category.isEmpty()
                    || description.isEmpty()
                    || location.isEmpty()) {

                System.out.println(
                    "All product details are required!"
                );

                return;
            }

            LocalDate date = LocalDate.parse(dateInput);

            String itemId = "L" + lostCounter;

            LostItem item = new LostItem(
                itemId,
                name,
                category,
                description,
                location,
                date
            );

            // Save item directly to MySQL
            lostDAO.save(item);

            // Update memory only after successful database insert
            lostItems.add(item);

            lostCounter++;

            System.out.println(
                "\nLost product added successfully!"
            );

            System.out.println(item);

        } catch (Exception e) {

            System.out.println(
                "Error adding lost product: " + e.getMessage()
            );
        }
    }

    // =========================================
    // 10. ADD FOUND ITEM
    // =========================================

    public static void addFoundItem() {

        System.out.println("\n----- REPORT FOUND PRODUCT -----");

        try {

            System.out.print("Enter product name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter category: ");
            String category = sc.nextLine().trim();

            System.out.print("Enter description: ");
            String description = sc.nextLine().trim();

            System.out.print("Enter found location: ");
            String location = sc.nextLine().trim();

            System.out.print("Enter found date (YYYY-MM-DD): ");
            String dateInput = sc.nextLine().trim();

            if (name.isEmpty() || category.isEmpty()
                    || description.isEmpty()
                    || location.isEmpty()) {

                System.out.println(
                    "All product details are required!"
                );

                return;
            }

            LocalDate date = LocalDate.parse(dateInput);

            String itemId = "F" + foundCounter;

            FoundItem item = new FoundItem(
                itemId,
                name,
                category,
                description,
                location,
                date
            );

            // Save item directly to MySQL
            foundDAO.save(item);

            // Update memory only after successful database insert
            foundItems.add(item);

            foundCounter++;

            System.out.println(
                "\nFound product added successfully!"
            );

            System.out.println(item);

        } catch (Exception e) {

            System.out.println(
                "Error adding found product: " + e.getMessage()
            );
        }
    }

    // =========================================
    // 11. VIEW LOST ITEMS
    // =========================================

    public static void viewLostItems() {

        System.out.println("\n----- LOST PRODUCTS -----");

        try {

            // Fetch latest records from MySQL
            lostItems = new ArrayList<>(
                lostDAO.findAll()
            );

            if (lostItems.isEmpty()) {

                System.out.println(
                    "No lost products reported yet."
                );

                return;
            }

            for (LostItem item : lostItems) {

                System.out.println(item);
                System.out.println("--------------------------");
            }

        } catch (Exception e) {

            System.out.println(
                "Error fetching lost products: " + e.getMessage()
            );
        }
    }

    // =========================================
    // 12. VIEW FOUND ITEMS
    // =========================================

    public static void viewFoundItems() {

        System.out.println("\n----- FOUND PRODUCTS -----");

        try {

            // Fetch latest records from MySQL
            foundItems = new ArrayList<>(
                foundDAO.findAll()
            );

            if (foundItems.isEmpty()) {

                System.out.println(
                    "No found products reported yet."
                );

                return;
            }

            for (FoundItem item : foundItems) {

                System.out.println(item);
                System.out.println("--------------------------");
            }

        } catch (Exception e) {

            System.out.println(
                "Error fetching found products: " + e.getMessage()
            );
        }
    }

    // =========================================
    // 13. SEARCH ITEM BY ID
    // =========================================

    public static void searchItemById() {

        System.out.println("\n========== SEARCH ITEM ==========");

        System.out.print("Enter Item ID (L101 / F101): ");

        String itemId = sc.nextLine().trim().toUpperCase();

        if (itemId.isEmpty()) {

            System.out.println("Item ID cannot be empty!");
            return;
        }

        try {

            // Search in LOST items
            if (itemId.startsWith("L")) {

                LostItem item = lostDAO.findById(itemId);

                if (item != null) {

                    System.out.println("\nLost Item Found!");
                    System.out.println(item);

                } else {

                    System.out.println(
                        "\nNo lost item found with ID: " + itemId
                    );
                }

            }

            // Search in FOUND items
            else if (itemId.startsWith("F")) {

                FoundItem item = foundDAO.findById(itemId);

                if (item != null) {

                    System.out.println("\nFound Item Found!");
                    System.out.println(item);

                } else {

                    System.out.println(
                        "\nNo found item found with ID: " + itemId
                    );
                }

            }

            else {

                System.out.println(
                    "Invalid ID format! Use L for Lost or F for Found."
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Error searching item: " + e.getMessage()
            );
        }
    }

    // =========================================
    // 14. UPDATE CLAIM STATUS
    // =========================================

    public static void updateClaimStatus() {

        System.out.println(
            "\n========== UPDATE CLAIM STATUS =========="
        );

        System.out.print("Enter Found Item ID: ");

        String itemId = sc.nextLine().trim().toUpperCase();

        if (itemId.isEmpty()) {

            System.out.println("Item ID cannot be empty!");
            return;
        }

        // Only Found Items can be marked as claimed
        if (!itemId.startsWith("F")) {

            System.out.println(
                "Invalid ID! Enter a Found Item ID such as F101."
            );

            return;
        }

        try {

            // Step 1: Find item in database
            FoundItem item = foundDAO.findById(itemId);

            if (item == null) {

                System.out.println(
                    "No found item exists with ID: " + itemId
                );

                return;
            }

            // Step 2: Display current item details
            System.out.println("\nFound Item Details:");
            System.out.println(item);

            System.out.println(
                "\nCurrent Claim Status: "
                + (item.isClaimed() ? "CLAIMED" : "NOT CLAIMED")
            );

            // Step 3: Ask admin for new status
            System.out.println("\nSelect New Status:");
            System.out.println("1. CLAIMED");
            System.out.println("2. NOT CLAIMED");

            System.out.print("Enter your choice: ");

            String statusChoice = sc.nextLine().trim();

            boolean newStatus;

            if (statusChoice.equals("1")) {

                newStatus = true;

            } else if (statusChoice.equals("2")) {

                newStatus = false;

            } else {

                System.out.println("Invalid status choice!");
                return;
            }

            // Step 4: Update status in MySQL
            foundDAO.updateClaimStatus(itemId, newStatus);

            // Step 5: Retrieve updated record
            FoundItem updatedItem = foundDAO.findById(itemId);

            if (updatedItem == null) {

                System.out.println(
                    "Status update could not be verified."
                );

                return;
            }

            System.out.println(
                "\nClaim status updated successfully!"
            );

            System.out.println("\nUpdated Item Details:");
            System.out.println(updatedItem);

        } catch (Exception e) {

            System.out.println(
                "Error updating claim status: " + e.getMessage()
            );
        }
    }

    // =========================================
// DELETE ITEM
// =========================================

public static void deleteItem() {

    System.out.println("\n========== DELETE ITEM ==========");

    System.out.print("Enter Item ID (L101 / F101): ");

    String itemId = sc.nextLine().trim().toUpperCase();

    // Step 1: Validate empty input
    if (itemId.isEmpty()) {

        System.out.println("Item ID cannot be empty!");
        return;
    }

    try {

        // =====================================
        // DELETE LOST ITEM
        // =====================================

        if (itemId.startsWith("L")) {

            // Find item first
            LostItem item = lostDAO.findById(itemId);

            if (item == null) {

                System.out.println(
                    "No lost item found with ID: " + itemId
                );

                return;
            }

            // Display item before deletion
            System.out.println("\nItem to be deleted:");
            System.out.println(item);

            // Ask for confirmation
            System.out.print(
                "\nAre you sure you want to delete this item? (Y/N): "
            );

            String confirmation = sc.nextLine().trim();

            if (!confirmation.equalsIgnoreCase("Y")) {

                System.out.println("Deletion cancelled.");
                return;
            }

            // Delete from MySQL
            lostDAO.deleteById(itemId);

            // Verify deletion
            LostItem deletedItem = lostDAO.findById(itemId);

            if (deletedItem == null) {

                // Refresh in-memory list
                lostItems = new ArrayList<>(
                    lostDAO.findAll()
                );

                System.out.println(
                    "\nLost item deleted successfully!"
                );

            } else {

                System.out.println(
                    "\nDeletion could not be verified."
                );
            }
        }

        // =====================================
        // DELETE FOUND ITEM
        // =====================================

        else if (itemId.startsWith("F")) {

            // Find item first
            FoundItem item = foundDAO.findById(itemId);

            if (item == null) {

                System.out.println(
                    "No found item found with ID: " + itemId
                );

                return;
            }

            // Display item before deletion
            System.out.println("\nItem to be deleted:");
            System.out.println(item);

            // Ask for confirmation
            System.out.print(
                "\nAre you sure you want to delete this item? (Y/N): "
            );

            String confirmation = sc.nextLine().trim();

            if (!confirmation.equalsIgnoreCase("Y")) {

                System.out.println("Deletion cancelled.");
                return;
            }

            // Delete from MySQL
            foundDAO.deleteById(itemId);

            // Verify deletion
            FoundItem deletedItem = foundDAO.findById(itemId);

            if (deletedItem == null) {

                // Refresh in-memory list
                foundItems = new ArrayList<>(
                    foundDAO.findAll()
                );

                System.out.println(
                    "\nFound item deleted successfully!"
                );

            } else {

                System.out.println(
                    "\nDeletion could not be verified."
                );
            }
        }

        // =====================================
        // INVALID ID PREFIX
        // =====================================

        else {

            System.out.println(
                "Invalid ID format! Use L for Lost or F for Found."
            );
        }

    } catch (Exception e) {

        System.out.println(
            "Error deleting item: " + e.getMessage()
        );
    }
}

    // =========================================
    // 15. SMART MATCHING ENGINE
    // =========================================

    public static void runSmartMatching() {

        System.out.println(
            "\n========== SMART MATCHING ENGINE =========="
        );

        try {

            // Fetch latest records from MySQL
            lostItems = new ArrayList<>(
                lostDAO.findAll()
            );

            foundItems = new ArrayList<>(
                foundDAO.findAll()
            );

            if (lostItems.isEmpty() || foundItems.isEmpty()) {

                System.out.println(
                    "Not enough data to perform matching."
                );

                System.out.println(
                    "You need at least one Lost Item and one Found Item."
                );

                return;
            }

            // Find potential matches
            List<MatchResult> matches =
                MatchingService.findAllMatches(
                    lostItems,
                    foundItems
                );

            // Display matching results
            if (matches.isEmpty()) {

                System.out.println(
                    "No potential matches found."
                );

            } else {

                for (MatchResult match : matches) {

                    System.out.println(
                        match.getLostItem().getItemId()
                        + " (" + match.getLostItem().getItemName() + ")"
                        + " <--> "
                        + match.getFoundItem().getItemId()
                        + " (" + match.getFoundItem().getItemName() + ")"
                        + " | Score: "
                        + match.getScore() + "%"
                    );
                }
            }

            System.out.println(
                "\n============================================"
            );

            System.out.println(
                "Total Lost Items: " + lostItems.size()
            );

            System.out.println(
                "Total Found Items: " + foundItems.size()
            );

            System.out.println(
                "Total Comparisons: "
                + ((long) lostItems.size() * foundItems.size())
            );

            System.out.println(
                "Potential Matches: " + matches.size()
            );

            System.out.println(
                "============================================"
            );

            System.out.println("\n=== GEMINI AI MATCHING ===");
            MatchService.matchItems(lostItems, foundItems);

        } catch (Exception e) {

            System.out.println(
                "Matching failed: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}
