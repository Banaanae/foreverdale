package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command533 extends LogicCommand {
    public Command533(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 533;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(0, "m_offerIndex", 0);
        reflector.reflectInt(0, "m_gemBundleDataGlobalID", 0);
        reflector.reflectBool(false, "m_usePurchasedItem", false);
        reflector.reflectInt(-1, "m_usePurchasedItemTargetId", -1);
        reflector.reflectString(LogicReflector.DEFAULT_STRING, "m_scoreUi", LogicReflector.DEFAULT_STRING);
    }
}
