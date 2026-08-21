package com.banaanae.foreverdale.database.managers.components;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.logic.component.LogicComponent;
import com.banaanae.foreverdale.logic.component.LogicResourceStorageComponent;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.data.TablesData.LogicResourceData;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StoredResourcesManager {

    public static void add(Connection conn, long accountId, int res, int amount) throws SQLException {

        if (amount < 0) {
            return;
        }

        // Find the game object that represents this account's resource storage.
        long storageId;

        try (PreparedStatement ps = conn.prepareStatement("""
                SELECT id
                FROM game_objects
                WHERE owner_id = ?
                """)) {

            ps.setLong(1, accountId);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new SQLException("No resource storage object found for account " + accountId);
                }

                storageId = rs.getLong("id");
            }
        }

        // Make sure the component exists.
        try (PreparedStatement ps = conn.prepareStatement("""
                INSERT INTO resource_storage_comp (id)
                VALUES (?)
                ON CONFLICT (id) DO NOTHING
                """)) {

            ps.setLong(1, storageId);
            ps.executeUpdate();
        }

        // Add the resource.
        try (PreparedStatement ps = conn.prepareStatement("""
                INSERT INTO resource_storage_resources (id, res, quantity)
                VALUES (?, ?, ?)
                ON CONFLICT (id, res)
                DO UPDATE SET quantity =
                    resource_storage_resources.quantity + EXCLUDED.quantity
                """)) {

            ps.setLong(1, storageId);
            ps.setInt(2, res);
            ps.setInt(3, amount);
            ps.executeUpdate();
        }
    }

    public static void remove(long buildingId, int res, int amount) {

    }

    public static boolean removeCoins(long accountId, int amount) throws SQLException {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be > 0");
        }

        String sql = """
                UPDATE resource_storage_resources rsr
                SET quantity = rsr.quantity - ?
                FROM resource_storage_comp rsc
                JOIN game_objects go ON go.id = rsc.id
                WHERE rsr.id = rsc.id
                  AND go.owner_id = ?
                  AND go.global_id = 100100000
                  AND rsr.res = 300000
                  AND rsr.quantity >= ?
                RETURNING rsr.quantity
                """;

        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, amount);
            ps.setLong(2, accountId);
            ps.setInt(3, amount);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    // Building/resource doesn't exist,
                    // or there isn't enough of the resource.
                    return false;
                }

                int remaining = rs.getInt(1);
                return true;
            }
        }
    }

    public static void get(Connection conn, long buildingId, LogicGameObject obj) throws SQLException {
        String sql = """
                SELECT res, quantity
                FROM resource_storage_resources
                WHERE id = ?
                """;

        LogicResourceStorageComponent comp = new LogicResourceStorageComponent(obj);

        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setLong(1, buildingId);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    int resourceId = rs.getInt("res");
                    int count = rs.getInt("quantity");

                    comp.storedResources.put((LogicResourceData) LogicDataTables.getDataById(resourceId), count);
                }
            }
        }

        obj.addComponent(comp);
    }
}
