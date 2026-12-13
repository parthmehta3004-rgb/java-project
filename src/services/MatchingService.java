
package services;

import model.Item;
import model.LostItem;
import model.FoundItem;
import model.MatchResult;

import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MatchingService {

    private static final int NAME_WEIGHT = 30;
    private static final int CATEGORY_WEIGHT = 20;
    private static final int DESCRIPTION_WEIGHT = 20;
    private static final int LOCATION_WEIGHT = 20;
    private static final int DATE_WEIGHT = 10;

    private static final int MATCH_THRESHOLD = 65;

    // =========================================
    // 1. Calculate complete matching score
    // =========================================

    public static int calculateMatchScore(
            Item lostItem, Item foundItem) {

        validateItems(lostItem, foundItem);

        int nameScore = calculateTextScore(
                lostItem.getItemName(),
                foundItem.getItemName(),
                NAME_WEIGHT
        );

        int categoryScore = calculateTextScore(
                lostItem.getCategory(),
                foundItem.getCategory(),
                CATEGORY_WEIGHT
        );

        int descriptionScore = calculateTextScore(
                lostItem.getDescription(),
                foundItem.getDescription(),
                DESCRIPTION_WEIGHT
        );

        int locationScore = calculateTextScore(
                lostItem.getLocation(),
                foundItem.getLocation(),
                LOCATION_WEIGHT
        );

        int dateScore = calculateDateScore(
                lostItem, foundItem
        );

        return nameScore
                + categoryScore
                + descriptionScore
                + locationScore
                + dateScore;
    }

    // =========================================
    // 2. Validate input objects
    // =========================================

    private static void validateItems(
            Item lostItem, Item foundItem) {

        if (lostItem == null || foundItem == null) {

            throw new IllegalArgumentException(
                    "Items cannot be null"
            );
        }

        if (!"LOST".equalsIgnoreCase(lostItem.getItemType())
                || !"FOUND".equalsIgnoreCase(foundItem.getItemType())) {

            throw new IllegalArgumentException(
                    "First item must be LOST and second must be FOUND"
            );
        }
    }

    // =========================================
    // 3. Calculate weighted text similarity
    // =========================================

    private static int calculateTextScore(
            String text1, String text2, int weight) {

        double similarity = tokenSimilarity(text1, text2);

        return (int) Math.round(similarity * weight);
    }

    // =========================================
    // 4. Calculate Jaccard similarity
    // =========================================

    private static double tokenSimilarity(
            String text1, String text2) {

        Set<String> set1 = getTokens(text1);
        Set<String> set2 = getTokens(text2);

        if (set1.isEmpty() || set2.isEmpty()) {
            return 0.0;
        }

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        return (double) intersection.size()
                / union.size();
    }

    // =========================================
    // 5. Convert text into normalized tokens
    // =========================================

    private static Set<String> getTokens(String text) {

        if (text == null || text.isBlank()) {
            return new HashSet<>();
        }

        String normalized = text
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .trim();

        if (normalized.isEmpty()) {
            return new HashSet<>();
        }

        return new HashSet<>(
                Arrays.asList(normalized.split("\\s+"))
        );
    }

    // =========================================
    // 6. Calculate date similarity
    // =========================================

    private static int calculateDateScore(
            Item lostItem, Item foundItem) {

        if (lostItem.getDateReported() == null
                || foundItem.getDateReported() == null) {

            return 0;
        }

        long days = Math.abs(
                ChronoUnit.DAYS.between(
                        lostItem.getDateReported(),
                        foundItem.getDateReported()
                )
        );

        if (days <= 1) return DATE_WEIGHT;
        if (days <= 3) return 7;
        if (days <= 7) return 4;
        if (days <= 14) return 1;

        return 0;
    }

    // =========================================
    // 7. Check potential match
    // =========================================

    public static boolean isPotentialMatch(int score) {
        return score >= MATCH_THRESHOLD;
    }

    // =========================================
    // 8. Find matches between ALL Lost and Found Items
    // =========================================

    public static List<MatchResult> findAllMatches(
            List<LostItem> lostItems,
            List<FoundItem> foundItems) {

        List<MatchResult> results = new ArrayList<>();

        if (lostItems == null || foundItems == null) {

            throw new IllegalArgumentException(
                    "Item lists cannot be null"
            );
        }

        // Outer loop: Iterate through Lost Items
        for (LostItem lost : lostItems) {

            // Inner loop: Iterate through Found Items
            for (FoundItem found : foundItems) {

                // Calculate matching score
                int score = calculateMatchScore(
                        lost, found
                );

                // Keep only potential matches
                if (isPotentialMatch(score)) {

                    MatchResult result = new MatchResult(
                            lost,
                            found,
                            score
                    );

                    results.add(result);
                }
            }
        }

        // Sort matches by highest score first
        results.sort(
                Comparator.comparingInt(MatchResult::getScore)
                        .reversed()
        );

        return results;
    }

    // =========================================
    // 9. Display detailed matching breakdown
    // =========================================

    public static void displayMatchBreakdown(
            Item lostItem, Item foundItem) {

        validateItems(lostItem, foundItem);

        int nameScore = calculateTextScore(
                lostItem.getItemName(),
                foundItem.getItemName(),
                NAME_WEIGHT
        );

        int categoryScore = calculateTextScore(
                lostItem.getCategory(),
                foundItem.getCategory(),
                CATEGORY_WEIGHT
        );

        int descriptionScore = calculateTextScore(
                lostItem.getDescription(),
                foundItem.getDescription(),
                DESCRIPTION_WEIGHT
        );

        int locationScore = calculateTextScore(
                lostItem.getLocation(),
                foundItem.getLocation(),
                LOCATION_WEIGHT
        );

        int dateScore = calculateDateScore(
                lostItem, foundItem
        );

        int totalScore = nameScore
                + categoryScore
                + descriptionScore
                + locationScore
                + dateScore;

        System.out.println("\n========== MATCH BREAKDOWN ==========");

        System.out.println(
                "Lost Item  : " + lostItem.getItemName()
        );

        System.out.println(
                "Found Item : " + foundItem.getItemName()
        );

        System.out.println("-------------------------------------");

        System.out.println(
                "Name Score        : " + nameScore + "/30"
        );

        System.out.println(
                "Category Score    : " + categoryScore + "/20"
        );

        System.out.println(
                "Description Score : " + descriptionScore + "/20"
        );

        System.out.println(
                "Location Score    : " + locationScore + "/20"
        );

        System.out.println(
                "Date Score        : " + dateScore + "/10"
        );

        System.out.println("-------------------------------------");

        System.out.println(
                "TOTAL SCORE       : " + totalScore + "/100"
        );

        if (isPotentialMatch(totalScore)) {

            System.out.println("RESULT            : POTENTIAL MATCH");

        } else {

            System.out.println("RESULT            : NO STRONG MATCH");
        }

        System.out.println("=====================================");
    }
}
