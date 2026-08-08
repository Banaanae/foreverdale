package com.banaanae.foreverdale.networking;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.logic.server.LogicConfig;
import com.banaanae.foreverdale.titan.ArrayUtils;
import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public abstract class Messaging {
    protected Client session;
    protected ByteStream stream; 
    
    public abstract void encode();
    public abstract void decode();
    public abstract void execute();
    public abstract int getMessageType();
    public abstract int getMessageVersion();
    
    public Messaging(Client session) {
        this.session = session;
    }
    
    public void send() {
        encryptAndWrite(session);
    }
    
    public void sendToSession(int sessionId) {
        final Client client = Server.sessions.get(sessionId);
        encryptAndWrite(client);
    }
    
    public void sendToSessions(ArrayList<Integer> sessionIds) {
        if (!sessionIds.isEmpty()) {
            for (int sessionId : Server.sessions.keySet()) {
                Client client = Server.sessions.get(sessionId);
                encryptAndWrite(client);
            }
        }
    }
    
    public void sendToAll() {
        for (int sessionId : Server.sessions.keySet()) {
            Client client = Server.sessions.get(sessionId);
            encryptAndWrite(client);
        }
    }

    public void encryptAndWrite(Client client) {
        try {
            byte[] payload = getPayload(client);

            OutputStream out = client.getOutputStream();
            out.write(payload, 0, payload.length);
            out.flush();
        } catch (IOException ex) {
            System.getLogger(Messaging.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    private byte[] getPayload(Client client) {
        if (this.getMessageType() < 20000) {
            Debugger.error("Attempted to send client message");
        }
        
        this.encode();
        int id = this.getMessageType();
        byte[] payload = LogicConfig.Crypto.ACTIVATED
                ? client.crypto.encrypt(id, this.stream.buffer)
                : this.stream.buffer;
        byte[] header = writeHeader(id, payload.length, this.getMessageVersion());
        payload = ArrayUtils.concat(header, payload);
        payload = ArrayUtils.concat(payload, new byte[] {(byte) 0xFF, (byte) 0xFF
                , (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00});
        
        return payload;
    }
    
    private byte[] writeHeader(int id, int length, int version) {
        byte[] header = new byte[7];

        header[0] = (byte) ((id >>> 8) & 0xFF);
        header[1] = (byte) (id & 0xFF);

        header[2] = (byte) ((length >>> 16) & 0xFF);
        header[3] = (byte) ((length >>> 8) & 0xFF);
        header[4] = (byte) (length & 0xFF);

        header[5] = (byte) ((version >>> 8) & 0xFF);
        header[6] = (byte) (version & 0xFF);

        return header;
    }
}
