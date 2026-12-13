
package model;

import java.util.Objects;

public class MatchResult {

    // =========================================
    // 1. Instance Variables
    // =========================================

    private final Item lostItem;
    private final Item foundItem;
    private final int score;

    // =========================================
    // 2. Constructor
    // =========================================

    public MatchResult(
            Item lostItem,
            Item foundItem,
            int score) {

        // Validate Lost Item
        if (lostItem == null) {
            throw new IllegalArgumentException(
                    "Lost item cannot be null"
            );
        }

        // Validate Found Item
        if (foundItem == null) {
            throw new IllegalArgumentException(
                    "Found item cannot be null"
            );
        }

        // Validate item types
        if (!"LOST".equalsIgnoreCase(lostItem.getItemType())
                || !"FOUND".equalsIgnoreCase(foundItem.getItemType())) {

            throw new IllegalArgumentException(
                    "Invalid item types. Expected LOST and FOUND."
            );
        }

        // Validate matching score
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                    "Score must be between 0 and 100"
            );
        }

        this.lostItem = lostItem;
        this.foundItem = foundItem;
        this.score = score;
    }

    // =========================================
    // 3. Getters
    // =========================================

    public Item getLostItem() {
        return lostItem;
    }

    public Item getFoundItem() {
        return foundItem;
    }

    public int getScore() {
        return score;
    }

    // =========================================
    // 4. Check whether it is a potential match
    // =========================================

    public boolean isPotentialMatch() {
        return score >= 65;
    }

    // =========================================
    // 5. Display Match Result
    // =========================================

    @Override
    public String toString() {

        return "MatchResult {" +
                "Lost Item = " + lostItem.getItemId() +
                " (" + lostItem.getItemName() + ")" +
                ", Found Item = " + foundItem.getItemId() +
                " (" + foundItem.getItemName() + ")" +
                ", Score = " + score + "/100" +
                ", Potential Match = " + isPotentialMatch() +
                '}';
    }

    // =========================================
    // 6. Equality Check
    // =========================================

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof MatchResult)) {
            return false;
        }

        MatchResult other = (MatchResult) obj;

        return score == other.score
                && Objects.equals(
                        lostItem.getItemId(),
                        other.lostItem.getItemId()
                )
                && Objects.equals(
                        foundItem.getItemId(),
                        other.foundItem.getItemId()
                );
    }

    @Override
    public int hashCode() {

        return Objects.hash(
                lostItem.getItemId(),
                foundItem.getItemId(),
                score
        );
    }
}
