package com.banaanae.foreverdale.database.managers.components;

import com.banaanae.foreverdale.logic.component.LogicResidenceComponent;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResidenceManager {
    public static void addWorker(Connection conn, long buildingId, int worker) throws SQLException {
        String sql = """
            UPDATE residence_comp
            SET workers = array_append(workers, ?)
            WHERE id = ?
              AND NOT (? = ANY(workers))
            """;

        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setInt(1, worker);
            statement.setLong(2, buildingId);
            statement.setInt(3, worker);

            statement.executeUpdate();
        }
    }

    public static void get(Connection conn, long buildingId, LogicGameObject obj) throws SQLException {
        String sql = """
                SELECT workers, new_workers
                FROM residence_comp
                WHERE id = ?
                """;

        LogicResidenceComponent comp = new LogicResidenceComponent(obj);

        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setLong(1, buildingId);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    int workerId = rs.getInt("res");

                    comp.workers.put(workerId, null);
                }
            }
        }

        obj.addComponent(comp);
    }
}
