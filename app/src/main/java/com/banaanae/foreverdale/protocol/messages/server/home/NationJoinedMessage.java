package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.database.managers.AvatarsManager;
import com.banaanae.foreverdale.database.managers.NationMembersManager;
import com.banaanae.foreverdale.database.managers.NationsManager;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
import com.banaanae.foreverdale.logic.avatar.LogicNation;
import com.banaanae.foreverdale.logic.reflectable.nation.LogicNationMember;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

import java.sql.SQLException;

public class NationJoinedMessage extends PiranhaMessage {
    public NationJoinedMessage(Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[40]);
    }

    @Override
    public void encode() {
        stream.writeLongLong(1);

        try {
            long id = NationsManager.create();
            NationMembersManager.join(id, session.accountId.toLong());
            AvatarsManager.get(session.accountId.toLong()).encode(stream);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getMessageType() {
        return 24549;
    }
}
