package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.logic.reflectable.scene.LogicCart;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CartsManager {
    public static LogicCart load(ResultSet rs) throws SQLException {
        LogicCart cart = new LogicCart();

        cart.attachedToBuilding = new LogicReflectableReferenceBase(rs.getInt("attached_to_building"));
        cart.m_createTick = rs.getLong("create_tick");
        cart.m_completeTick = rs.getLong("complete_tick");

        return cart;
    }
}
