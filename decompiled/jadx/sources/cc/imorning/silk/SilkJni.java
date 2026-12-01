package cc.imorning.silk;

import android.util.Log;
import java.io.File;
import kotlin.jvm.internal.C15509j;
import p687vo.C19606c0;

/* JADX INFO: loaded from: classes.dex */
public class SilkJni {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SilkJni";
    private final String pcmSuffix = "pcm";
    private final String silkSuffix = "silk";

    public static final class InnerClass {
        public static final InnerClass INSTANCE = new InnerClass();
        private static final SilkJni silkJni = new SilkJni();

        private InnerClass() {
        }

        public final SilkJni getSilkJni() {
            return silkJni;
        }
    }

    public SilkJni() {
        System.loadLibrary("silk");
    }

    private final native int nativeDecode(String str, String str2, int i10);

    private final native int nativeEncode(String str, String str2, int i10);

    private final native String nativeGetSilkVersion();

    public final void decode(String str, String str2, AudioConfig.AudioSampleRate audioSampleRate) {
        String str3;
        str.getClass();
        str2.getClass();
        audioSampleRate.getClass();
        if (new File(str).exists()) {
            if (str2.length() == 0) {
                str3 = str;
                str2 = new File(C19606c0.m93824Q(str3, this.silkSuffix, this.pcmSuffix, false, 4, null)).getAbsolutePath();
                str2.getClass();
            } else {
                str3 = str;
            }
            nativeDecode(str3, str2, audioSampleRate.getRate());
        }
    }

    public final void encode(String str, String str2, AudioConfig.AudioSampleRate audioSampleRate) {
        str.getClass();
        str2.getClass();
        audioSampleRate.getClass();
        if (new File(str).exists()) {
            nativeEncode(str, str2, audioSampleRate.getRate());
            return;
        }
        Log.e(TAG, "encode failed,file " + str + " not exist");
    }

    public final String getPcmSuffix() {
        return this.pcmSuffix;
    }

    public final String getSilkSuffix() {
        return this.silkSuffix;
    }

    public final String getVersion() {
        return nativeGetSilkVersion();
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final SilkJni getInstance() {
            return InnerClass.INSTANCE.getSilkJni();
        }

        private Companion() {
        }
    }
}
