package cc.imorning.silk;

import java.io.File;
import p687vo.C19606c0;

/* JADX INFO: loaded from: classes.dex */
public final class SilkEncoder extends SilkJni {
    public static final SilkEncoder INSTANCE = new SilkEncoder();

    private SilkEncoder() {
    }

    public static /* synthetic */ String doEncode$default(SilkEncoder silkEncoder, String str, String str2, AudioConfig.AudioSampleRate audioSampleRate, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            audioSampleRate = AudioConfig.AudioSampleRate.SAMPLE_RATE_16K;
        }
        return silkEncoder.doEncode(str, str2, audioSampleRate);
    }

    public final String doEncode(String str, String str2, AudioConfig.AudioSampleRate audioSampleRate) {
        str.getClass();
        audioSampleRate.getClass();
        str.length();
        String absolutePath = new File(str).getAbsolutePath();
        if (str2 == null || str2.length() == 0) {
            str2 = new File(C19606c0.m93824Q(str, getPcmSuffix(), getSilkSuffix(), false, 4, null)).getAbsolutePath();
        }
        if (str2 == null) {
            return null;
        }
        absolutePath.getClass();
        encode(absolutePath, str2, audioSampleRate);
        return str2;
    }
}
