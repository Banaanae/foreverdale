package com.banaanae.foreverdale.logic.data;

import com.banaanae.foreverdale.titan.csv.CSVNode;

public class LogicGameDataTables extends LogicDataTables {
    public LogicGameDataTables() {
        super();
    }

    @Override
    public void initDataTable(CSVNode node, int id) {
        switch (id) {
            case 22: {
                // unk
                break;
            }
            case 39: {
                // unk2
                break;
            }
            case 54: {
                // unk3
                break;
            }
            case 62: {
                // unk4
                break;
            }
            default: {
                super.initDataTable(node, id);
                break;
            }
        }
    }

    @Override
    public void createReferences() {
        // TODO
        super.createReferences();
    }

    @Override
    public LogicDataTable createTable(CSVNode node, int id) {
        // TODO
        return super.createTable(node, id);
    }
}
