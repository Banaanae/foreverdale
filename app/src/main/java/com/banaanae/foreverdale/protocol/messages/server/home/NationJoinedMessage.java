package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
import com.banaanae.foreverdale.logic.avatar.LogicNation;
import com.banaanae.foreverdale.logic.reflectable.nation.LogicNationMember;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

public class NationJoinedMessage extends PiranhaMessage {
    public NationJoinedMessage(Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[40]);
    }

    @Override
    public void encode() {
        stream.writeLongLong(1);
        LogicClientAvatar newAvatar = new LogicClientAvatar();
        newAvatar.nation = new LogicNation();
        LogicNationMember member = new LogicNationMember();
        member.id = 1;
        member._new = true;
        newAvatar.nation.members.add(member);
        newAvatar.encode(stream);
    }

    @Override
    public int getMessageType() {
        return 24549;
    }
}
