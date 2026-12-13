
package main;

import database.LostItemDAO;
import database.FoundItemDAO;

import model.LostItem;
import model.FoundItem;
import model.MatchResult;

import services.MatchingService;

import java.time.LocalDate;
import java.util.List;

public class DatabaseMatchingTest {

    public static void main(String[] args) {

        LostItemDAO lostDAO = new LostItemDAO();
        FoundItemDAO foundDAO = new FoundItemDAO();

        try {

            // =================================
            // 1. Insert a sample Found Item
            // =================================

            FoundItem sample = foundDAO.findById("F502");

            if (sample == null) {

                sample = new FoundItem(
                        "F502",
                        "Apple MacBook Charger",
                        "Electronics",
                        "Apple MacBook charger",
                        "Library",
                        LocalDate.now()
                );

                foundDAO.save(sample);
            }

            // =================================
            // 2. Fetch data from MySQL
            // =================================

            List<LostItem> lostItems =
                    lostDAO.findAll();

            List<FoundItem> foundItems =
                    foundDAO.findAll();

            System.out.println("\n========== DATABASE DATA ==========");

            System.out.println(
                    "Lost Items: " + lostItems.size()
            );

            System.out.println(
                    "Found Items: " + foundItems.size()
            );

            // =================================
            // 3. Run Matching Engine
            // =================================

            List<MatchResult> matches =
                    MatchingService.findAllMatches(
                            lostItems,
                            foundItems
                    );

            // =================================
            // 4. Display Matching Results
            // =================================

            System.out.println("\n========== DATABASE MATCHING RESULTS ==========");

            if (matches.isEmpty()) {

                System.out.println("No potential matches found.");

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

            // =================================
            // 5. Summary
            // =================================

            System.out.println("\n================================");

            System.out.println(
                    "Total Comparisons: "
                    + (lostItems.size() * foundItems.size())
            );

            System.out.println(
                    "Potential Matches: " + matches.size()
            );

            System.out.println("================================");

        } catch (Exception e) {

            System.out.println("Database matching failed!");
            e.printStackTrace();
        }
    }
}
