package p278d8;

import com.zijun.voicelib.asr.AsrConfig;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: d8.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13027d {
    /* JADX INFO: renamed from: a */
    public static final boolean m70181a(String str) {
        str.getClass();
        return C15526s.m79938b(str, AsrConfig.LANGUAGE_ENGLISH) || C15526s.m79938b(str, AsrConfig.LANGUAGE_CHINESE);
    }

    /* JADX INFO: renamed from: b */
    public static final String m70182b(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode == 93072369) {
            return str.equals("ar_il") ? "ara" : "zh";
        }
        if (iHashCode == 96647668) {
            return !str.equals(AsrConfig.LANGUAGE_ENGLISH) ? "zh" : "en";
        }
        if (iHashCode != 115862300) {
            return "zh";
        }
        str.equals(AsrConfig.LANGUAGE_CHINESE);
        return "zh";
    }
}
