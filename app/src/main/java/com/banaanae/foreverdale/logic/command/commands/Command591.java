package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command591 extends LogicCommand {
    public Command591(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 591;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_buildingGlobalId", 0);
        reflector.reflectBool(false, "m_isNationBuilding", false);
        reflector.reflectReflectablePointerBase(null, "m_pRecipe", -1);
        reflector.reflectInt(0, "m_amount", 0);
        super.reflect(reflector);
    }
}
