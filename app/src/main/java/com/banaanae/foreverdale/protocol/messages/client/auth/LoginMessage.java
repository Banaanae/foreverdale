package com.banaanae.foreverdale.protocol.messages.client.auth;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
import com.banaanae.foreverdale.logic.server.LogicConfig;
import com.banaanae.foreverdale.logic.server.LogicVersion;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.auth.LoginFailedMessage;
import com.banaanae.foreverdale.protocol.messages.server.auth.LoginOkMessage;
import com.banaanae.foreverdale.protocol.messages.server.auth.ServerHelloMessage;
import com.banaanae.foreverdale.protocol.messages.server.home.OwnHomeDataMessage;
import com.banaanae.foreverdale.titan.LogicCompressedString;
import com.banaanae.foreverdale.titan.LogicLong;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.enums.LoginFailedReason;

public class LoginMessage extends PiranhaMessage {    
    LogicLong accountId;
    String token;

    public LoginMessage(byte[] payload, Client session) {
        super(session);
        this.stream = DataStream.getByteStream(payload);
    }
    @Override
    public void decode() {
        if (!LogicConfig.Crypto.ACTIVATED)
            return;

        this.accountId = this.stream.readLong();
        this.token = this.stream.readString();
        this.stream.readInt(); // major
        this.stream.readInt(); // minor
        this.stream.readInt(); // build
        this.stream.readString(); // content hash
        this.stream.readString();
        this.stream.readString();
        this.stream.readString();
        this.stream.readString(); // device
        this.stream.readInt(); // locale
        this.stream.readString(); // device locale
        this.stream.readString();
        this.stream.readString(); // os version
        this.stream.readBoolean(); // is android
        this.stream.readStringReference();
        this.stream.readStringReference();
        this.stream.readStringReference();
        this.stream.readBoolean();
        this.stream.readString();
        this.stream.readInt();
        this.stream.readVInt();
        this.stream.readStringReference();
        this.stream.readStringReference();
        this.stream.readStringReference();
        this.stream.readStringReference();
        this.stream.readStringReference();
        this.stream.readVInt();
        this.stream.readString();
        this.stream.readStringReference();
        this.stream.readStringReference();
        this.stream.readStringReference();

        if (stream.readBoolean()) {
            new LogicCompressedString().decode(stream);
        }

        new LogicCompressedString().decode(stream);
        this.stream.readVInt();
        this.stream.readBoolean();
    }
    
    @Override
    public void execute() {
        // TODO: verify user is authenticated and allowed
        if (false) {
            // System.out.println("User logged in:" + accountId.toLong());
            session.accountId = new LogicLong(0, 1); // accountId;
        } else {
            session.accountId = new LogicLong(0, 1);
            try {
                LogicClientAvatar.createDefaultAvatar(session.accountId.toLong());
            } catch (Throwable _) {

            }
        }

        new LoginOkMessage(session).send();
        new OwnHomeDataMessage(session).send();
    }
    
    @Override
    public int getMessageType() {
        return 10101;
    }
} // 000000000000000100000028414141414141414141414141414141414141414141414141414141414141414141414141414141410000000b000000000000006300000028613333336533636230633637653839343732613834346132633465316563653831306665643830330000000000000000ffffffff0000000b506978656c20372050726f17d90aa000000005656e2d41550000002431393739643438382d643635612d343935332d613831652d366163383532336631363265000000023136010000000000000010376363356639363331616462643036370000000001000000006b8b45670200000000000000000000000531312e393900000000000000000000000000000000000000000000000000000000000c00000000789c0300000000010000
