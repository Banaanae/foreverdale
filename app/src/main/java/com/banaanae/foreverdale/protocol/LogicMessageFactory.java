package com.banaanae.foreverdale.protocol;

import java.util.HashMap;
import java.util.Map;

import com.banaanae.foreverdale.protocol.messages.client.auth.AttributionMessage;
import com.banaanae.foreverdale.protocol.messages.client.auth.ClientHelloMessage;
import com.banaanae.foreverdale.protocol.messages.client.auth.KeepAliveMessage;
import com.banaanae.foreverdale.protocol.messages.client.auth.LoginMessage;
import com.banaanae.foreverdale.protocol.messages.client.home.ChangeAvatarNameMessage;
import com.banaanae.foreverdale.protocol.messages.client.home.EndClientTurnMessage;
import com.banaanae.foreverdale.protocol.messages.client.home.VerifyTimeMessage;
import com.banaanae.foreverdale.protocol.messages.client.village.RenameWorkerMessage;

public final class LogicMessageFactory {
    private static final Map<Integer, Class<? extends PiranhaMessage>> TYPE_MAP = new HashMap<>();

    private LogicMessageFactory() {}

    public static Class<? extends PiranhaMessage> createMessageByType(int id) {
        return switch (id) {
            case 10100 -> ClientHelloMessage.class;
            case 10101 -> LoginMessage.class;
            case 10108 -> KeepAliveMessage.class;
            case 13971 -> RenameWorkerMessage.class;
            case 16543 -> EndClientTurnMessage.class;
            case 16544 -> VerifyTimeMessage.class;
            case 17582 -> ChangeAvatarNameMessage.class;
            case 30000 -> AttributionMessage.class;
            default -> null;
        };
    }
}