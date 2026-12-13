
package database;

import model.FoundItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FoundItemDAO {

    // =========================================
    // 1. INSERT FOUND ITEM
    // =========================================

    public void save(FoundItem item) throws SQLException {

        String sql = """
                INSERT INTO items
                (item_id, item_name, category, description,
                 location, date_reported, claimed, item_type)
                VALUES (?, ?, ?, ?, ?, ?, ?, 'FOUND')
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, item.getItemId());
            statement.setString(2, item.getItemName());
            statement.setString(3, item.getCategory());
            statement.setString(4, item.getDescription());
            statement.setString(5, item.getLocation());

            if (item.getDateReported() == null) {
                statement.setNull(6, java.sql.Types.DATE);
            } else {
                statement.setDate(
                        6,
                        Date.valueOf(item.getDateReported())
                );
            }

            statement.setBoolean(7, item.isClaimed());

            statement.executeUpdate();

            System.out.println("Found item saved successfully!");
        }
    }

    // =========================================
    // 2. FETCH ALL FOUND ITEMS
    // =========================================

    public List<FoundItem> findAll() throws SQLException {

        List<FoundItem> foundItems = new ArrayList<>();

        String sql = "SELECT * FROM items WHERE item_type = 'FOUND'";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             Statement statement = connection.createStatement();

             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {

                FoundItem item = mapResultSetToFoundItem(resultSet);

                foundItems.add(item);
            }
        }

        return foundItems;
    }

    // =========================================
    // 3. FETCH FOUND ITEM BY ID
    // =========================================

    public FoundItem findById(String itemId) throws SQLException {

        String sql =
                "SELECT * FROM items WHERE item_id = ? AND item_type = 'FOUND'";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, itemId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return mapResultSetToFoundItem(resultSet);
                }
            }
        }

        return null;
    }

    // =========================================
    // 4. UPDATE CLAIM STATUS
    // =========================================

    public boolean updateClaimStatus(
            String itemId,
            boolean claimed) throws SQLException {

        String sql =
                "UPDATE items SET claimed = ? WHERE item_id = ? AND item_type = 'FOUND'";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setBoolean(1, claimed);
            statement.setString(2, itemId);

            return statement.executeUpdate() > 0;
        }
    }

    // =========================================
    // 5. DELETE FOUND ITEM
    // =========================================

    public boolean deleteById(String itemId) throws SQLException {

        String sql =
                "DELETE FROM items WHERE item_id = ? AND item_type = 'FOUND'";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, itemId);

            return statement.executeUpdate() > 0;
        }
    }

    // =========================================
    // 6. MAP RESULTSET TO JAVA OBJECT
    // =========================================

    private FoundItem mapResultSetToFoundItem(
            ResultSet resultSet) throws SQLException {

        String itemId = resultSet.getString("item_id");
        String itemName = resultSet.getString("item_name");
        String category = resultSet.getString("category");
        String description = resultSet.getString("description");
        String location = resultSet.getString("location");

        Date sqlDate = resultSet.getDate("date_reported");

        LocalDate dateReported =
                (sqlDate == null) ? null : sqlDate.toLocalDate();

        boolean claimed = resultSet.getBoolean("claimed");

        FoundItem item = new FoundItem(
                itemId,
                itemName,
                category,
                description,
                location,
                dateReported
        );

        item.setClaimed(claimed);

        return item;
    }
}
