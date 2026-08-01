package com.banaanae.foreverdale.logic.server;

import com.banaanae.foreverdale.titan.enums.CryptoTypes;

public class LogicConfig {
    public static final int PORT = 9339;
    public static final String SERVER_NAME = "Server";
    
    // Patcher
    
    public static final class Queue {
        public static final int MAX_SIZE = 1024;
        public static final boolean DISCONNECT_ON_OVERFILL = true;
        public static final boolean WARN_ON_OVERFILL = true;
    }
    
    public static final class Session {
        public static final int TIMEOUT_SECONDS = 15;
        public static final int MAX_CONNECTIONS = 100;
        public static final int MAX_CONNECTIONS_PER_IP = 10;
    }

    // Logger

    public static final class Crypto {
        public static final boolean ACTIVATED = true;
        public static final int TYPE = CryptoTypes.PEPPER;
        
        public static final class RC4 {
            public static final String KEY = "fhsd6f86f67rt8fw78fw789we78r9789wer6re";
            public static final String NONCE = "nonce";
        }
        public static final class Pepper {
            public static final String CLIENT_SECRET_KEY = "BB14D6FD2B7C9823EAEDB4338CB7237F61E422D23C4977F74ADA052702C0C62D";
            public static final String SERVER_PUBLIC_KEY = "eee5b8e6e9dd3cb02a0795b5aa7f403ddb7574c5644d9a5b09848bf9fd121054";
        }
    }
}
