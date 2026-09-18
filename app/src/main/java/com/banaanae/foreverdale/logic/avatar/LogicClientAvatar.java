package com.banaanae.foreverdale.logic.avatar;

import com.banaanae.foreverdale.database.managers.AvatarsManager;
import com.banaanae.foreverdale.logic.containers.LogicScene;
import com.banaanae.foreverdale.logic.reflectable.DeliverableManager;
import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;
import com.banaanae.foreverdale.titan.json.LogicJSONObject;
import com.banaanae.foreverdale.titan.json.LogicJSONParser;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicRawOutReflector;

import java.sql.SQLException;

public class LogicClientAvatar {
    public LogicScene scene;
    public LogicVillage village;
    public LogicNation nation;

    public long accountId;
    public String name;
    public int expLevel;
    public int reputation;
    public int cumulativeReputation;
    public int cumulativeValleyReputation;
    public int banner;
    public boolean nameSetByUser;
    public int expPoints;
    public int diamonds;
    public int freeDiamonds;
    public int score;
    public boolean onStrike;
    public int lastSeenTime;
    public boolean isTimeZoneOffsetSet;
    public int timeZoneOffset;
    public long nameChangeLockedTimeSeconds;

    public LogicClientAvatar() {
    }

    public void encode(ByteStream stream) {
        stream.writeLongLong(accountId);
        stream.writeStringReference(name);
        stream.writeInt(banner);
        stream.writeVInt(expLevel);
        stream.writeVInt(reputation);
        stream.writeVInt(cumulativeReputation);
        stream.writeVInt(cumulativeValleyReputation);


        LogicRawOutReflector dm =  new LogicRawOutReflector(stream);
        new DeliverableManager().reflect(dm);

        if (nation != null) {
            stream.writeBoolean(true);
            stream.writeLongLong(1);
        } else {
            stream.writeBoolean(false);
        }

        stream.writeBoolean(nameSetByUser);
        stream.writeString(""); // facebookId
        stream.writeInt(expPoints);
        stream.writeInt(diamonds);
        stream.writeInt(freeDiamonds);
        stream.writeInt(score);
        stream.writeInt(0); // cumulative_purchased_diamonds

        final boolean isCompressed = false;
        stream.writeBoolean(isCompressed);
        if (isCompressed) {
            ByteStream reflectorStream = new ByteStream(new byte[1024]);
            final LogicRawOutReflector reflector = new LogicRawOutReflector(reflectorStream);
            village.reflect(reflector);
            stream.writeBytes(stream.buffer, stream.buffer.length);
        } else {
            final LogicJSONOutReflector reflector = new LogicJSONOutReflector(new LogicJSONObject());
            reflector.reflectInt(10, "version", 10);
            // reflector.reflectBool(true, "is_new", false);

            village.reflect(reflector);
            String homeJson = LogicJSONParser.createJSONString(reflector.currentObject, 64);
            System.out.println(homeJson);
            stream.writeString(homeJson);
        }

        stream.writeLongLong(1);
        stream.writeLongLong(1);
        stream.writeBoolean(onStrike);
        stream.writeInt(lastSeenTime);
        stream.writeInt(0); // surveyState
        stream.writeBoolean(isTimeZoneOffsetSet);
        stream.writeInt(timeZoneOffset);
        stream.writeLongLong(nameChangeLockedTimeSeconds);
        stream.writeVInt(0); // totalSpendUSD
        stream.writeLongLong(-1); // lastPurchaseTime
        stream.writeVInt(0); // totalPurchaseCount
    }

    public static void createDefaultAvatar(long accountId) {
        try {
            AvatarsManager.create(accountId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
