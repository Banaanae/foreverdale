package com.banaanae.foreverdale.logic.avatar;

import com.banaanae.foreverdale.logic.containers.LogicScene;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.reflectable.DeliverableManager;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectManager;
import com.banaanae.foreverdale.logic.unknown.ntf;
import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;
import com.banaanae.foreverdale.titan.json.LogicJSONObject;
import com.banaanae.foreverdale.titan.json.LogicJSONParser;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicRawOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;
import com.banaanae.foreverdale.titan.time.xTimer;

import java.util.ArrayList;
import java.util.List;

public class LogicClientAvatar {
    LogicScene scene;

    public LogicVillage village;
    public LogicNation nation;

    public LogicClientAvatar() {
        this.scene = new LogicScene();
        this.nation = null;

        this.village = new LogicVillage(scene, nation);
    }

    public void encode(ByteStream stream) {
        stream.writeLongLong(1);
        stream.writeStringReference(""); // Likely  name
        stream.writeInt(0); // reg state
        stream.writeVInt(1); // level
        stream.writeVInt(0); // reputation
        stream.writeVInt(0);
        stream.writeVInt(0); // culm valley rep


        LogicRawOutReflector dm =  new LogicRawOutReflector(stream);
        new DeliverableManager().reflect(dm);

        if (false) { // maybe something to do with is new?
            stream.writeBoolean(true);
            stream.writeLongLong(1);
        } else {
            stream.writeBoolean(false);
        }

        stream.writeBoolean(false);
        stream.writeString("");
        stream.writeInt(8); // xp
        stream.writeInt(0);
        stream.writeInt(0);
        stream.writeInt(0);
        stream.writeInt(0);

        final boolean isRaw = false;
        stream.writeBoolean(isRaw);
        if (isRaw) {
            ByteStream reflectorStream = new ByteStream(new byte[1024]);
            final LogicRawOutReflector reflector = new LogicRawOutReflector(reflectorStream);
            village.reflect(reflector);
            stream.writeBytes(stream.buffer, stream.buffer.length);
        } else {
            final LogicJSONOutReflector reflector = new LogicJSONOutReflector(new LogicJSONObject());
            village.reflect(reflector);
            stream.writeString(LogicJSONParser.createJSONString(reflector.currentObject, 64));
        }

        stream.writeLongLong(1);
        stream.writeLongLong(1);
        stream.writeBoolean(false);
        stream.writeInt(0);
        stream.writeInt(0);
        stream.writeBoolean(false);
        stream.writeInt(0);
        stream.writeLongLong(1);
        stream.writeVInt(0);
        stream.writeLongLong(1);
        stream.writeVInt(0);
    }
}
