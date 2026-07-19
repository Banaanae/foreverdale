package com.banaanae.foreverdale.titan.reflectable;

import com.banaanae.foreverdale.titan.json.LogicJSONObject;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public abstract class LogicReflectable {
    public void destruct() {}

    public abstract int getReflectableType();

    public int getReflectableDataSchemaVersion() {
        return 0;
    }

    public abstract void reflect(LogicReflector reflector);

    public void reflectAndMigrate(LogicReflector reflector, int newVer) {}

    public int getReflectableId() {
        return 0;
    }

    public void setReflectableId(int newId) {

    }

    // save()
    // toJSONString()
    // toFormattedJSONString()

    public void save(LogicJSONObject obj) {
        final LogicJSONOutReflector reflector = new LogicJSONOutReflector(obj);
        final int dataSchemaVersion = getReflectableDataSchemaVersion();

        int reflectedVer = reflector.reflectInt(dataSchemaVersion, LogicReflector.SCHEMA_VERSION, 0);
        if (reflectedVer >= dataSchemaVersion) {
            reflect(reflector);
        } else {
            reflectAndMigrate(reflector, reflectedVer);
        }
        reflector.destruct();
    }

    // load(LogicJSONObject, ReflectableIdMap)
    // encode(ChecksumEncoder)
    // decode(ByteStream, ReflectableIdMap)
}
