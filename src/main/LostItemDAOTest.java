
package main;

import database.LostItemDAO;
import model.LostItem;

import java.time.LocalDate;
import java.util.List;

public class LostItemDAOTest {

    public static void main(String[] args) {

        LostItemDAO dao = new LostItemDAO();

        try {

            // 1. Create a Lost Item
            LostItem item = new LostItem(
                    "L501",
                    "MacBook Charger",
                    "Electronics",
                    "Apple MacBook charger",
                    "Library",
                    LocalDate.now()
            );

            // 2. Insert into MySQL
            dao.save(item);

            // 3. Fetch all Lost Items
            List<LostItem> items = dao.findAll();

            System.out.println("\n========== DATABASE RECORDS ==========");

            for (LostItem lostItem : items) {
                System.out.println(lostItem);
                System.out.println("--------------------------------");
            }

            // 4. Fetch by ID
            LostItem fetched = dao.findById("L501");

            if (fetched != null) {
                System.out.println("\n========== SEARCH RESULT ==========");
                System.out.println(fetched);
            } else {
                System.out.println("Item not found!");
            }

        } catch (Exception e) {

            System.out.println("Database operation failed!");
            e.printStackTrace();
        }
    }
}
