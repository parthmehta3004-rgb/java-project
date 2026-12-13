
package main;

import database.FoundItemDAO;
import model.FoundItem;

import java.time.LocalDate;
import java.util.List;

public class FoundItemDAOTest {

    public static void main(String[] args) {

        FoundItemDAO dao = new FoundItemDAO();

        try {

            // 1. Create Found Item
            FoundItem item = new FoundItem(
                    "F501",
                    "Wireless Mouse",
                    "Electronics",
                    "Black Logitech wireless mouse",
                    "Computer Lab",
                    LocalDate.now()
            );

            // 2. Insert into MySQL
            dao.save(item);

            // 3. Fetch All Found Items
            List<FoundItem> items = dao.findAll();

            System.out.println("\n========== FOUND ITEMS ==========");

            for (FoundItem foundItem : items) {
                System.out.println(foundItem);
                System.out.println("--------------------------------");
            }

            // 4. Fetch by ID
            FoundItem fetched = dao.findById("F501");

            if (fetched != null) {
                System.out.println("\n========== SEARCH RESULT ==========");
                System.out.println(fetched);
            }

            // 5. Update Claim Status
            boolean updated = dao.updateClaimStatus("F501", true);

            System.out.println(
                    "\nClaim Status Updated: " + updated
            );

            // Verify updated status
            FoundItem updatedItem = dao.findById("F501");

            if (updatedItem != null) {
                System.out.println(
                        "Claimed Status: " + updatedItem.isClaimed()
                );
            }

            // 6. Delete test record
            boolean deleted = dao.deleteById("F501");

            System.out.println(
                    "Test Record Deleted: " + deleted
            );

        } catch (Exception e) {

            System.out.println("Database operation failed!");
            e.printStackTrace();
        }
    }
}
