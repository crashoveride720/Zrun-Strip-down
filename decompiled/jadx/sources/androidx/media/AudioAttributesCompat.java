package androidx.media;

import android.media.AudioAttributes;
import android.util.SparseIntArray;
import com.umeng.analytics.pro.C11843d0;
import p634t5.InterfaceC18693d;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompat implements InterfaceC18693d {

    /* JADX INFO: renamed from: b */
    public static final SparseIntArray f4625b;

    /* JADX INFO: renamed from: c */
    public static boolean f4626c;

    /* JADX INFO: renamed from: d */
    public static final int[] f4627d;

    /* JADX INFO: renamed from: a */
    public AudioAttributesImpl f4628a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4625b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f4627d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    public AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f4628a = audioAttributesImpl;
    }

    /* JADX INFO: renamed from: a */
    public static int m5388a(boolean z10, int i10, int i11) {
        if ((i10 & 1) == 1) {
            return z10 ? 1 : 7;
        }
        if ((i10 & 4) == 4) {
            return z10 ? 0 : 6;
        }
        switch (i11) {
            case 0:
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z10 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z10) {
                    return 3;
                }
                C11843d0.m64994a("Unknown usage value ", i11, " in audio attributes");
                return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m5389b(int i10) {
        switch (i10) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i10;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    /* JADX INFO: renamed from: c */
    public static AudioAttributesCompat m5390c(Object obj) {
        if (f4626c) {
            return null;
        }
        return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesImpl audioAttributesImpl = this.f4628a;
        AudioAttributesImpl audioAttributesImpl2 = ((AudioAttributesCompat) obj).f4628a;
        if (audioAttributesImpl == null) {
            return audioAttributesImpl2 == null;
        }
        return audioAttributesImpl.equals(audioAttributesImpl2);
    }

    public int hashCode() {
        return this.f4628a.hashCode();
    }

    public String toString() {
        return this.f4628a.toString();
    }

    public AudioAttributesCompat() {
    }
}
