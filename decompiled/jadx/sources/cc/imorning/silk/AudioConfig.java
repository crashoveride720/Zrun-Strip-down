package cc.imorning.silk;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.LogType;

/* JADX INFO: loaded from: classes.dex */
public final class AudioConfig {
    public static final AudioConfig INSTANCE = new AudioConfig();

    public static final class AudioChannelConfig {
        public static final int CHANNEL_IN_MONO = 16;
        public static final int CHANNEL_IN_STEREO = 12;
        public static final AudioChannelConfig INSTANCE = new AudioChannelConfig();

        private AudioChannelConfig() {
        }
    }

    public static final class AudioFormat {
        public static final AudioFormat INSTANCE = new AudioFormat();
        public static final int PCM_16 = 2;
        public static final int PCM_24 = 21;
        public static final int PCM_32 = 22;
        public static final int PCM_8 = 3;
        public static final int PCM_FLOAT = 4;

        private AudioFormat() {
        }
    }

    public enum AudioMaxSampleRate {
        SAMPLE_RATE_8K(8000),
        SAMPLE_RATE_12K(ErrorCode.MSP_ERROR_HTTP_BASE),
        SAMPLE_RATE_16K(16000),
        SAMPLE_RATE_24K(24000);

        private final int rate;

        AudioMaxSampleRate(int i10) {
            this.rate = i10;
        }

        public final int getRate() {
            return this.rate;
        }
    }

    public enum AudioSampleRate {
        SAMPLE_RATE_8K(8000),
        SAMPLE_RATE_12K(ErrorCode.MSP_ERROR_HTTP_BASE),
        SAMPLE_RATE_16K(16000),
        SAMPLE_RATE_24K(24000),
        SAMPLE_RATE_32K(LogType.UNEXP_KNOWN_REASON),
        SAMPLE_RATE_44K(44100),
        SAMPLE_RATE_48K(48000);

        private final int rate;

        AudioSampleRate(int i10) {
            this.rate = i10;
        }

        public final int getRate() {
            return this.rate;
        }
    }

    private AudioConfig() {
    }
}
