package com.banaanae.foreverdale.protocol.messages.client.auth;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.logic.server.LogicConfig;
import com.banaanae.foreverdale.logic.server.LogicVersion;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.auth.LoginFailedMessage;
import com.banaanae.foreverdale.protocol.messages.server.auth.LoginOkMessage;
import com.banaanae.foreverdale.protocol.messages.server.auth.ServerHelloMessage;
import com.banaanae.foreverdale.protocol.messages.server.home.OwnHomeDataMessage;
import com.banaanae.foreverdale.titan.LogicCompressedString;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.enums.LoginFailedReason;

public class LoginMessage extends PiranhaMessage {    
    public LoginMessage(byte[] payload, Client session) {
        super(session);
        this.stream = DataStream.getByteStream(payload);
    }
    @Override
    public void decode() {
        if (!LogicConfig.Crypto.ACTIVATED)
            return;

        this.stream.readLong(); // account id
        this.stream.readString(); // token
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
        new LoginOkMessage(session).send();
        new OwnHomeDataMessage(session).send();
    }
    
    @Override
    public int getMessageType() {
        return 10101;
    }
}
