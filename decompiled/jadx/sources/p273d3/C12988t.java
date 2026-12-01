package p273d3;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.media3.common.C1072a;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Objects;
import p567q2.C17549a0;
import p567q2.C17564i;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p745y2.C20440k;

/* JADX INFO: renamed from: d3.t */
/* JADX INFO: loaded from: classes.dex */
public final class C12988t {

    /* JADX INFO: renamed from: a */
    public final String f73452a;

    /* JADX INFO: renamed from: b */
    public final String f73453b;

    /* JADX INFO: renamed from: c */
    public final String f73454c;

    /* JADX INFO: renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f73455d;

    /* JADX INFO: renamed from: e */
    public final boolean f73456e;

    /* JADX INFO: renamed from: f */
    public final boolean f73457f;

    /* JADX INFO: renamed from: g */
    public final boolean f73458g;

    /* JADX INFO: renamed from: h */
    public final boolean f73459h;

    /* JADX INFO: renamed from: i */
    public final boolean f73460i;

    /* JADX INFO: renamed from: j */
    public final boolean f73461j;

    /* JADX INFO: renamed from: k */
    public final boolean f73462k;

    /* JADX INFO: renamed from: l */
    public final boolean f73463l;

    /* JADX INFO: renamed from: o */
    public float f73466o = -3.4028235E38f;

    /* JADX INFO: renamed from: m */
    public int f73464m = -1;

    /* JADX INFO: renamed from: n */
    public int f73465n = -1;

    public C12988t(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f73452a = (String) C18598a.m90016e(str);
        this.f73453b = str2;
        this.f73454c = str3;
        this.f73455d = codecCapabilities;
        this.f73459h = z10;
        this.f73460i = z11;
        this.f73461j = z12;
        this.f73456e = z13;
        this.f73457f = z14;
        this.f73458g = z15;
        this.f73462k = z16;
        this.f73463l = C17549a0.m85626o(str2);
    }

    /* JADX INFO: renamed from: A */
    public static boolean m70083A() {
        String str = Build.MANUFACTURER;
        return str.equals("Xiaomi") || str.equals("OPPO") || str.equals("realme") || str.equals("motorola") || str.equals("LENOVO");
    }

    /* JADX INFO: renamed from: B */
    public static boolean m70084B(String str) {
        return false;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m70085C(String str, int i10) {
        if (!"video/hevc".equals(str) || 2 != i10) {
            return false;
        }
        String str2 = Build.DEVICE;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    /* JADX INFO: renamed from: D */
    public static boolean m70086D(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) ? false : true;
    }

    /* JADX INFO: renamed from: E */
    public static C12988t m70087E(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new C12988t(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !m70091i(codecCapabilities) || m70084B(str)) ? false : true, codecCapabilities != null && m70094u(codecCapabilities), z14 || (codecCapabilities != null && m70093t(codecCapabilities)), m70092n(codecCapabilities));
    }

    /* JADX INFO: renamed from: a */
    public static int m70088a(String str, String str2, int i10) {
        int i11;
        if (i10 > 1 || i10 > 0 || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2)) {
            return i10;
        }
        if ("audio/ac3".equals(str2)) {
            i11 = 6;
        } else {
            i11 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        C18642w.m90344i("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i10 + " to " + i11 + "]");
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static Point m70089b(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C18643w0.m90428j(i10, widthAlignment) * widthAlignment, C18643w0.m90428j(i11, heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m70090d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointM70089b = m70089b(videoCapabilities, i10, i11);
        int i12 = pointM70089b.x;
        int i13 = pointM70089b.y;
        if (d10 == -1.0d || d10 < 1.0d) {
            return videoCapabilities.isSizeSupported(i12, i13);
        }
        double dFloor = Math.floor(d10);
        if (!videoCapabilities.areSizeAndRateSupported(i12, i13, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i12, i13);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m70091i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX INFO: renamed from: n */
    public static boolean m70092n(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface") && !m70083A();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m70093t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* JADX INFO: renamed from: u */
    public static boolean m70094u(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* JADX INFO: renamed from: y */
    public static boolean m70095y(String str) {
        return "audio/opus".equals(str);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m70096z(String str) {
        return Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* JADX INFO: renamed from: c */
    public Point m70097c(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f73455d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m70089b(videoCapabilities, i10, i11);
    }

    /* JADX INFO: renamed from: e */
    public C20440k m70098e(C1072a c1072a, C1072a c1072a2) {
        C1072a c1072a3;
        C1072a c1072a4;
        int i10;
        int i11 = !Objects.equals(c1072a.f4704o, c1072a2.f4704o) ? 8 : 0;
        if (this.f73463l) {
            if (c1072a.f4673A != c1072a2.f4673A) {
                i11 |= 1024;
            }
            boolean z10 = (c1072a.f4711v == c1072a2.f4711v && c1072a.f4712w == c1072a2.f4712w) ? false : true;
            if (!this.f73456e && z10) {
                i11 |= 512;
            }
            if ((!C17564i.m85713h(c1072a.f4677E) || !C17564i.m85713h(c1072a2.f4677E)) && !Objects.equals(c1072a.f4677E, c1072a2.f4677E)) {
                i11 |= 2048;
            }
            if (m70096z(this.f73452a) && !c1072a.m5408f(c1072a2)) {
                i11 |= 2;
            }
            int i12 = c1072a.f4713x;
            if (i12 != -1 && (i10 = c1072a.f4714y) != -1 && i12 == c1072a2.f4713x && i10 == c1072a2.f4714y && z10) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new C20440k(this.f73452a, c1072a, c1072a2, c1072a.m5408f(c1072a2) ? 3 : 2, 0);
            }
            c1072a3 = c1072a;
            c1072a4 = c1072a2;
        } else {
            c1072a3 = c1072a;
            c1072a4 = c1072a2;
            if (c1072a3.f4679G != c1072a4.f4679G) {
                i11 |= 4096;
            }
            if (c1072a3.f4680H != c1072a4.f4680H) {
                i11 |= 8192;
            }
            if (c1072a3.f4681I != c1072a4.f4681I) {
                i11 |= 16384;
            }
            if (i11 == 0 && "audio/mp4a-latm".equals(this.f73453b)) {
                Pair<Integer, Integer> pairM70053j = C12980o0.m70053j(c1072a3);
                Pair<Integer, Integer> pairM70053j2 = C12980o0.m70053j(c1072a4);
                if (pairM70053j != null && pairM70053j2 != null) {
                    int iIntValue = ((Integer) pairM70053j.first).intValue();
                    int iIntValue2 = ((Integer) pairM70053j2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C20440k(this.f73452a, c1072a3, c1072a4, 3, 0);
                    }
                }
            }
            if (!c1072a3.m5408f(c1072a4)) {
                i11 |= 32;
            }
            if (m70095y(this.f73453b)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new C20440k(this.f73452a, c1072a3, c1072a4, 1, 0);
            }
        }
        return new C20440k(this.f73452a, c1072a3, c1072a4, 0, i11);
    }

    /* JADX INFO: renamed from: f */
    public final float m70099f(int i10, int i11) {
        float f10 = 1024.0f;
        if (m70111v(i10, i11, 1024.0f)) {
            return 1024.0f;
        }
        float f11 = LlmConfig.TEMPERATURE_MIN;
        while (true) {
            float f12 = f10 - f11;
            if (Math.abs(f12) <= 5.0f) {
                return f11;
            }
            float f13 = (f12 / 2.0f) + f11;
            if (m70111v(i10, i11, f13)) {
                f11 = f13;
            } else {
                f10 = f13;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public float m70100g(int i10, int i11) {
        if (!this.f73463l) {
            return -3.4028235E38f;
        }
        float f10 = this.f73466o;
        if (f10 != -3.4028235E38f && this.f73464m == i10 && this.f73465n == i11) {
            return f10;
        }
        float fM70099f = m70099f(i10, i11);
        this.f73466o = fM70099f;
        this.f73464m = i10;
        this.f73465n = i11;
        return fM70099f;
    }

    /* JADX INFO: renamed from: h */
    public MediaCodecInfo.CodecProfileLevel[] m70101h() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f73455d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: j */
    public boolean m70102j(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f73455d;
        if (codecCapabilities == null) {
            m70113x("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m70113x("channelCount.aCaps");
            return false;
        }
        if (m70088a(this.f73452a, this.f73453b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        m70113x("channelCount.support, " + i10);
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m70103k(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f73455d;
        if (codecCapabilities == null) {
            m70113x("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m70113x("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        m70113x("sampleRate.support, " + i10);
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m70104l(C1072a c1072a, boolean z10) {
        Pair<Integer, Integer> pairM70053j = C12980o0.m70053j(c1072a);
        String str = c1072a.f4704o;
        if (str != null && str.equals("video/mv-hevc")) {
            String strM85627p = C17549a0.m85627p(this.f73454c);
            if (strM85627p.equals("video/mv-hevc")) {
                return true;
            }
            if (strM85627p.equals("video/hevc")) {
                pairM70053j = C12980o0.m70062s(c1072a);
            }
        }
        if (pairM70053j == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM70053j.first).intValue();
        int iIntValue2 = ((Integer) pairM70053j.second).intValue();
        if ("video/dolby-vision".equals(c1072a.f4704o)) {
            String str2 = this.f73453b;
            str2.getClass();
            switch (str2) {
                case "video/av01":
                case "video/hevc":
                    iIntValue2 = 0;
                    iIntValue = 2;
                    break;
                case "video/avc":
                    iIntValue = 8;
                    iIntValue2 = 0;
                    break;
            }
        }
        if (!this.f73463l && iIntValue != 42) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m70101h()) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z10) && !m70085C(this.f73453b, iIntValue))) {
                return true;
            }
        }
        m70113x("codec.profileLevel, " + c1072a.f4700k + ", " + this.f73454c);
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m70105m(C1072a c1072a) {
        return (Objects.equals(c1072a.f4704o, "audio/flac") && c1072a.f4681I == 22 && Build.VERSION.SDK_INT < 34 && this.f73452a.equals("c2.android.flac.decoder")) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public boolean m70106o(C1072a c1072a) {
        return m70109r(c1072a) && m70104l(c1072a, false) && m70105m(c1072a);
    }

    /* JADX INFO: renamed from: p */
    public boolean m70107p(C1072a c1072a) throws C12980o0.c {
        int i10;
        int i11;
        if (!m70109r(c1072a) || !m70104l(c1072a, true) || !m70105m(c1072a)) {
            return false;
        }
        if (!this.f73463l) {
            int i12 = c1072a.f4680H;
            return (i12 == -1 || m70103k(i12)) && ((i10 = c1072a.f4679G) == -1 || m70102j(i10));
        }
        int i13 = c1072a.f4711v;
        if (i13 <= 0 || (i11 = c1072a.f4712w) <= 0) {
            return true;
        }
        return m70111v(i13, i11, c1072a.f4715z);
    }

    /* JADX INFO: renamed from: q */
    public boolean m70108q() {
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(this.f73453b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m70101h()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m70109r(C1072a c1072a) {
        return this.f73453b.equals(c1072a.f4704o) || this.f73453b.equals(C12980o0.m70050g(c1072a));
    }

    /* JADX INFO: renamed from: s */
    public boolean m70110s(C1072a c1072a) {
        if (this.f73463l) {
            return this.f73456e;
        }
        Pair<Integer, Integer> pairM70053j = C12980o0.m70053j(c1072a);
        return pairM70053j != null && ((Integer) pairM70053j.first).intValue() == 42;
    }

    public String toString() {
        return this.f73452a;
    }

    /* JADX INFO: renamed from: v */
    public boolean m70111v(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f73455d;
        if (codecCapabilities == null) {
            m70113x("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m70113x("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iM70121c = C12994z.m70121c(videoCapabilities, i10, i11, d10);
            if (iM70121c == 2) {
                return true;
            }
            if (iM70121c == 1) {
                m70113x("sizeAndRate.cover, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
        }
        if (!m70090d(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || !m70086D(this.f73452a) || !m70090d(videoCapabilities, i11, i10, d10)) {
                m70113x("sizeAndRate.support, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
            m70112w("sizeAndRate.rotated, " + i10 + "x" + i11 + "@" + d10);
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m70112w(String str) {
        C18642w.m90337b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f73452a + ", " + this.f73453b + "] [" + C18643w0.f94551e + "]");
    }

    /* JADX INFO: renamed from: x */
    public final void m70113x(String str) {
        C18642w.m90337b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f73452a + ", " + this.f73453b + "] [" + C18643w0.f94551e + "]");
    }
}
