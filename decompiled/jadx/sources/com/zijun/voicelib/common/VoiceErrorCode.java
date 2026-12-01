package com.zijun.voicelib.common;

/* JADX INFO: loaded from: classes5.dex */
public final class VoiceErrorCode {
    public static final int ASR_AUDIO_ERROR = 2002;
    public static final int ASR_INVALID_AUDIO_FORMAT = 2005;
    public static final int ASR_NO_SPEECH = 2004;
    public static final int ASR_RECOGNITION_FAILED = 2003;
    public static final int ASR_START_FAILED = 2001;
    public static final int CANCELLED = 1005;
    public static final VoiceErrorCode INSTANCE = new VoiceErrorCode();
    public static final int INVALID_CONFIG = 1002;
    public static final int LLM_CHAT_FAILED = 3001;
    public static final int LLM_CONTENT_FILTERED = 3003;
    public static final int LLM_INVALID_REQUEST = 3005;
    public static final int LLM_RATE_LIMITED = 3004;
    public static final int LLM_TOKEN_EXCEEDED = 3002;
    public static final int NETWORK_ERROR = 1003;
    public static final int NOT_INITIALIZED = 1001;
    public static final int PLAYER_INIT_FAILED = 5001;
    public static final int PLAYER_INVALID_DATA = 5003;
    public static final int PLAYER_PLAY_FAILED = 5002;
    public static final int RESOURCE_RELEASED = 1006;
    public static final int TIMEOUT = 1004;
    public static final int TTS_INVALID_PARAMS = 4004;
    public static final int TTS_SYNTHESIS_FAILED = 4001;
    public static final int TTS_TEXT_TOO_LONG = 4003;
    public static final int TTS_VOICE_NOT_FOUND = 4002;
    public static final int UNKNOWN = 1000;

    private VoiceErrorCode() {
    }
}
