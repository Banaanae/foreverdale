package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.logic.reflectable.scene.LogicObstacle;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;

public class ObstaclesManager {
    public static LogicObstacle load(ResultSet rs) throws SQLException {
        LogicObstacle obstacle = new LogicObstacle();

        obstacle.clear_t = rs.getLong("clear_t");
        obstacle.timer_g = rs.getLong("timer_g");
        obstacle.grow_t = rs.getInt("grow_t");
        obstacle.harv_p = rs.getBoolean("harv_p");
        obstacle.fade = rs.getInt("fade");

        Array harvlArray = rs.getArray("harvl");
        if (harvlArray != null) {
            Integer[] harvl = (Integer[]) harvlArray.getArray();
            obstacle.harv_l = new ArrayList<>(Arrays.asList(harvl));
        }

        obstacle.qid = rs.getInt("qid");

        return obstacle;
    }
}
