package com.zijun.voicelib.tts;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class TtsConfig {
    public static final Companion Companion = new Companion(null);
    public static final int PITCH_DEFAULT = 50;
    public static final int PITCH_MAX = 100;
    public static final int PITCH_MIN = 0;
    public static final int SAMPLE_RATE_16K = 16000;
    public static final int SAMPLE_RATE_24K = 24000;
    public static final int SAMPLE_RATE_8K = 8000;
    public static final int SAMPLE_RATE_DEFAULT = 16000;
    public static final int SPEED_DEFAULT = 50;
    public static final int SPEED_MAX = 100;
    public static final int SPEED_MIN = 0;
    public static final String VOICE_AISJIUXU = "aisjiuxu";
    public static final String VOICE_AISXPING = "aisxping";
    public static final String VOICE_DEFAULT = "x4_lingxiaoxuan_oral";
    public static final String VOICE_XIAOYAN = "xiaoyan";
    public static final int VOLUME_DEFAULT = 50;
    public static final int VOLUME_MAX = 100;
    public static final int VOLUME_MIN = 0;
    private final int pitch;
    private final int sampleRate;
    private final int speed;
    private final String voiceName;
    private final int volume;

    public /* synthetic */ TtsConfig(String str, int i10, int i11, int i12, int i13, int i14, C15509j c15509j) {
        this((i14 & 1) != 0 ? VOICE_DEFAULT : str, (i14 & 2) != 0 ? 50 : i10, (i14 & 4) != 0 ? 50 : i11, (i14 & 8) != 0 ? 50 : i12, (i14 & 16) != 0 ? 16000 : i13);
    }

    public static /* synthetic */ TtsConfig copy$default(TtsConfig ttsConfig, String str, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = ttsConfig.voiceName;
        }
        if ((i14 & 2) != 0) {
            i10 = ttsConfig.speed;
        }
        if ((i14 & 4) != 0) {
            i11 = ttsConfig.pitch;
        }
        if ((i14 & 8) != 0) {
            i12 = ttsConfig.volume;
        }
        if ((i14 & 16) != 0) {
            i13 = ttsConfig.sampleRate;
        }
        int i15 = i13;
        int i16 = i11;
        return ttsConfig.copy(str, i10, i16, i12, i15);
    }

    public final String component1() {
        return this.voiceName;
    }

    public final int component2() {
        return this.speed;
    }

    public final int component3() {
        return this.pitch;
    }

    public final int component4() {
        return this.volume;
    }

    public final int component5() {
        return this.sampleRate;
    }

    public final TtsConfig copy(String str, int i10, int i11, int i12, int i13) {
        str.getClass();
        return new TtsConfig(str, i10, i11, i12, i13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TtsConfig)) {
            return false;
        }
        TtsConfig ttsConfig = (TtsConfig) obj;
        return C15526s.m79938b(this.voiceName, ttsConfig.voiceName) && this.speed == ttsConfig.speed && this.pitch == ttsConfig.pitch && this.volume == ttsConfig.volume && this.sampleRate == ttsConfig.sampleRate;
    }

    public final int getPitch() {
        return this.pitch;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final int getSpeed() {
        return this.speed;
    }

    public final String getVoiceName() {
        return this.voiceName;
    }

    public final int getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return (((((((this.voiceName.hashCode() * 31) + Integer.hashCode(this.speed)) * 31) + Integer.hashCode(this.pitch)) * 31) + Integer.hashCode(this.volume)) * 31) + Integer.hashCode(this.sampleRate);
    }

    public String toString() {
        return "TtsConfig(voiceName=" + this.voiceName + ", speed=" + this.speed + ", pitch=" + this.pitch + ", volume=" + this.volume + ", sampleRate=" + this.sampleRate + ")";
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    public TtsConfig(String str, int i10, int i11, int i12, int i13) {
        str.getClass();
        this.voiceName = str;
        this.speed = i10;
        this.pitch = i11;
        this.volume = i12;
        this.sampleRate = i13;
    }

    public TtsConfig() {
        this(null, 0, 0, 0, 0, 31, null);
    }
}
