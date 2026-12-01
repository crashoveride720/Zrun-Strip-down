package com.zijun.voicelib.common;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class VoiceConfig {
    public static final Companion Companion = new Companion(null);
    public static final int LOG_LEVEL_DEBUG = 1;
    public static final int LOG_LEVEL_ERROR = 4;
    public static final int LOG_LEVEL_INFO = 2;
    public static final int LOG_LEVEL_VERBOSE = 0;
    public static final int LOG_LEVEL_WARN = 3;
    private final String apiKey;
    private final String apiSecret;
    private final String appId;
    private final int logLevel;
    private final String logPath;
    private String mac;

    public VoiceConfig(String str, String str2, String str3, String str4, int i10, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.appId = str;
        this.apiKey = str2;
        this.apiSecret = str3;
        this.mac = str4;
        this.logLevel = i10;
        this.logPath = str5;
    }

    public static /* synthetic */ VoiceConfig copy$default(VoiceConfig voiceConfig, String str, String str2, String str3, String str4, int i10, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = voiceConfig.appId;
        }
        if ((i11 & 2) != 0) {
            str2 = voiceConfig.apiKey;
        }
        if ((i11 & 4) != 0) {
            str3 = voiceConfig.apiSecret;
        }
        if ((i11 & 8) != 0) {
            str4 = voiceConfig.mac;
        }
        if ((i11 & 16) != 0) {
            i10 = voiceConfig.logLevel;
        }
        if ((i11 & 32) != 0) {
            str5 = voiceConfig.logPath;
        }
        int i12 = i10;
        String str6 = str5;
        return voiceConfig.copy(str, str2, str3, str4, i12, str6);
    }

    public final String component1() {
        return this.appId;
    }

    public final String component2() {
        return this.apiKey;
    }

    public final String component3() {
        return this.apiSecret;
    }

    public final String component4() {
        return this.mac;
    }

    public final int component5() {
        return this.logLevel;
    }

    public final String component6() {
        return this.logPath;
    }

    public final VoiceConfig copy(String str, String str2, String str3, String str4, int i10, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new VoiceConfig(str, str2, str3, str4, i10, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceConfig)) {
            return false;
        }
        VoiceConfig voiceConfig = (VoiceConfig) obj;
        return C15526s.m79938b(this.appId, voiceConfig.appId) && C15526s.m79938b(this.apiKey, voiceConfig.apiKey) && C15526s.m79938b(this.apiSecret, voiceConfig.apiSecret) && C15526s.m79938b(this.mac, voiceConfig.mac) && this.logLevel == voiceConfig.logLevel && C15526s.m79938b(this.logPath, voiceConfig.logPath);
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final String getApiSecret() {
        return this.apiSecret;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final int getLogLevel() {
        return this.logLevel;
    }

    public final String getLogPath() {
        return this.logPath;
    }

    public final String getMac() {
        return this.mac;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.appId.hashCode() * 31) + this.apiKey.hashCode()) * 31) + this.apiSecret.hashCode()) * 31) + this.mac.hashCode()) * 31) + Integer.hashCode(this.logLevel)) * 31;
        String str = this.logPath;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setMac(String str) {
        str.getClass();
        this.mac = str;
    }

    public String toString() {
        return "VoiceConfig(appId=" + this.appId + ", apiKey=" + this.apiKey + ", apiSecret=" + this.apiSecret + ", mac=" + this.mac + ", logLevel=" + this.logLevel + ", logPath=" + this.logPath + ")";
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ VoiceConfig(String str, String str2, String str3, String str4, int i10, String str5, int i11, C15509j c15509j) {
        this(str, str2, str3, str4, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? null : str5);
    }
}
