package com.banaanae.foreverdale.database.managers.components;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;

import java.sql.Connection;
import java.sql.SQLException;

public class ComponentsManager {
    public static void addComponents(Connection connection, long id, LogicGameObject obj) {
        try {
            StoredResourcesManager.get(connection, id, obj);
            ResidenceManager.get(connection, id, obj);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
