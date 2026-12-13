
package main;

import model.LostItem;
import model.FoundItem;
import model.MatchResult;
import services.MatchingService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MatchingTest {

    public static void main(String[] args) {

        // =====================================
        // 1. Create Lost Items
        // =====================================

        List<LostItem> lostItems = new ArrayList<>();

        lostItems.add(new LostItem(
                "L101",
                "Black Casio Watch",
                "Accessories",
                "Black Casio wrist watch",
                "Library",
                LocalDate.of(2026, 11, 5)
        ));

        lostItems.add(new LostItem(
                "L102",
                "iPhone 15",
                "Electronics",
                "Black Apple smartphone",
                "Cafeteria",
                LocalDate.of(2026, 11, 8)
        ));

        lostItems.add(new LostItem(
                "L103",
                "Blue Water Bottle",
                "Bottle",
                "Blue plastic water bottle",
                "Sports Ground",
                LocalDate.of(2026, 11, 10)
        ));

        // =====================================
        // 2. Create Found Items
        // =====================================

        List<FoundItem> foundItems = new ArrayList<>();

        foundItems.add(new FoundItem(
                "F101",
                "Casio Wrist Watch",
                "Accessories",
                "Dark black watch",
                "Library",
                LocalDate.of(2026, 11, 6)
        ));

        foundItems.add(new FoundItem(
                "F102",
                "Apple iPhone",
                "Electronics",
                "Black iPhone smartphone",
                "Cafeteria",
                LocalDate.of(2026, 11, 9)
        ));

        foundItems.add(new FoundItem(
                "F103",
                "Black Wallet",
                "Accessories",
                "Leather wallet",
                "Library",
                LocalDate.of(2026, 11, 5)
        ));

        // =====================================
        // 3. Display Input Data
        // =====================================

        System.out.println("\n========== LOST ITEMS ==========");

        for (LostItem item : lostItems) {
            System.out.println(
                    item.getItemId() + " : " + item.getItemName()
            );
        }

        System.out.println("\n========== FOUND ITEMS ==========");

        for (FoundItem item : foundItems) {
            System.out.println(
                    item.getItemId() + " : " + item.getItemName()
            );
        }

        // =====================================
        // 4. Find All Potential Matches
        // =====================================

        List<MatchResult> matches =
                MatchingService.findAllMatches(
                        lostItems,
                        foundItems
                );

        // =====================================
        // 5. Display Matching Results
        // =====================================

        System.out.println("\n========== SMART MATCHING RESULTS ==========");

        if (matches.isEmpty()) {

            System.out.println("No potential matches found.");

        } else {

            for (MatchResult match : matches) {

                System.out.println(
                        match.getLostItem().getItemId()
                        + " (" + match.getLostItem().getItemName() + ")"
                        + "  <-->  "
                        + match.getFoundItem().getItemId()
                        + " (" + match.getFoundItem().getItemName() + ")"
                        + "  | Score: "
                        + match.getScore() + "%"
                );
            }
        }

        // =====================================
        // 6. Display Summary
        // =====================================

        System.out.println("\n============================================");

        System.out.println(
                "Total Lost Items  : " + lostItems.size()
        );

        System.out.println(
                "Total Found Items : " + foundItems.size()
        );

        System.out.println(
                "Total Comparisons : "
                + (lostItems.size() * foundItems.size())
        );

        System.out.println(
                "Potential Matches : " + matches.size()
        );

        System.out.println("============================================");
    }
}
