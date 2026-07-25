package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.time.xTimer;

public class VerifyTimeResponseMessage extends PiranhaMessage {
    private final long clientSendTime;
    private final long serverReceiveTime;

    public VerifyTimeResponseMessage(Client session, long clientSendTime, long serverReceiveTime) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[40]);

        this.clientSendTime = clientSendTime;
        this.serverReceiveTime = serverReceiveTime;
    }

    @Override
    public void encode() {
        long nativeTime = xTimer.getNativeTime();

        stream.writeLongLong(clientSendTime);
        stream.writeLongLong(serverReceiveTime);

        stream.writeLongLong(1);
        stream.writeLongLong(0);
        double passed = xTimer.getPassedTimeUs(0, nativeTime);
        stream.writeLongLong((long) passed);
    }

    @Override
    public int getMessageType() {
        return 27969;
    }
}