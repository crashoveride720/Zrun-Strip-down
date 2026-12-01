package p679vb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import java.util.Arrays;
import kg.AbstractC15407z;
import ng.C16475f;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C19294f {

    /* JADX INFO: renamed from: c */
    public static final C19294f f97491c = new C19294f(new int[]{2}, 8);

    /* JADX INFO: renamed from: d */
    public static final C19294f f97492d = new C19294f(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: e */
    public static final int[] f97493e = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: renamed from: a */
    public final int[] f97494a;

    /* JADX INFO: renamed from: b */
    public final int f97495b;

    /* JADX INFO: renamed from: vb.f$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int[] m93230a() {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i10 : C19294f.f97493e) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i10).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    aVarM79731s.mo79454a(Integer.valueOf(i10));
                }
            }
            aVarM79731s.mo79454a(2);
            return C16475f.m82791n(aVarM79731s.m79747m());
        }
    }

    public C19294f(int[] iArr, int i10) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f97494a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f97494a = new int[0];
        }
        this.f97495b = i10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m93225b() {
        if (C15703m0.f83822a < 17) {
            return false;
        }
        String str = C15703m0.f83824c;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* JADX INFO: renamed from: c */
    public static C19294f m93226c(Context context) {
        return m93227d(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: d */
    public static C19294f m93227d(Context context, Intent intent) {
        if (m93225b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            return f97492d;
        }
        if (C15703m0.f83822a < 29 || !(C15703m0.m80651r0(context) || C15703m0.m80641m0(context))) {
            return (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f97491c : new C19294f(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
        }
        return new C19294f(a.m93230a(), 8);
    }

    /* JADX INFO: renamed from: e */
    public int m93228e() {
        return this.f97495b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19294f)) {
            return false;
        }
        C19294f c19294f = (C19294f) obj;
        return Arrays.equals(this.f97494a, c19294f.f97494a) && this.f97495b == c19294f.f97495b;
    }

    /* JADX INFO: renamed from: f */
    public boolean m93229f(int i10) {
        return Arrays.binarySearch(this.f97494a, i10) >= 0;
    }

    public int hashCode() {
        return this.f97495b + (Arrays.hashCode(this.f97494a) * 31);
    }

    public String toString() {
        int i10 = this.f97495b;
        String string = Arrays.toString(this.f97494a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 67);
        sb2.append("AudioCapabilities[maxChannelCount=");
        sb2.append(i10);
        sb2.append(", supportedEncodings=");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
