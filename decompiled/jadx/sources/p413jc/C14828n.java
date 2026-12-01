package p413jc;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15714w;
import p640tb.C18822o1;
import p701wb.C19694i;

/* JADX INFO: renamed from: jc.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C14828n {

    /* JADX INFO: renamed from: a */
    public final String f80788a;

    /* JADX INFO: renamed from: b */
    public final String f80789b;

    /* JADX INFO: renamed from: c */
    public final String f80790c;

    /* JADX INFO: renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f80791d;

    /* JADX INFO: renamed from: e */
    public final boolean f80792e;

    /* JADX INFO: renamed from: f */
    public final boolean f80793f;

    /* JADX INFO: renamed from: g */
    public final boolean f80794g;

    /* JADX INFO: renamed from: h */
    public final boolean f80795h;

    /* JADX INFO: renamed from: i */
    public final boolean f80796i;

    /* JADX INFO: renamed from: j */
    public final boolean f80797j;

    /* JADX INFO: renamed from: k */
    public final boolean f80798k;

    public C14828n(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f80788a = (String) C15678a.m80393e(str);
        this.f80789b = str2;
        this.f80790c = str3;
        this.f80791d = codecCapabilities;
        this.f80795h = z10;
        this.f80796i = z11;
        this.f80797j = z12;
        this.f80792e = z13;
        this.f80793f = z14;
        this.f80794g = z15;
        this.f80798k = C15714w.m80742o(str2);
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m76928A(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(C15703m0.f83823b)) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    public static C14828n m76929B(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new C14828n(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !m76934h(codecCapabilities) || m76942z(str)) ? false : true, codecCapabilities != null && m76938s(codecCapabilities), z14 || (codecCapabilities != null && m76936q(codecCapabilities)));
    }

    /* JADX INFO: renamed from: a */
    public static int m76930a(String str, String str2, int i10) {
        int i11;
        if (i10 > 1 || ((C15703m0.f83822a >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i10;
        }
        if ("audio/ac3".equals(str2)) {
            i11 = 6;
        } else {
            i11 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 59);
        sb2.append("AssumedMaxChannelAdjustment: ");
        sb2.append(str);
        sb2.append(", [");
        sb2.append(i10);
        sb2.append(" to ");
        sb2.append(i11);
        sb2.append("]");
        C15710s.m80717i("MediaCodecInfo", sb2.toString());
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static Point m76931c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C15703m0.m80638l(i10, widthAlignment) * widthAlignment, C15703m0.m80638l(i11, heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76932d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointM76931c = m76931c(videoCapabilities, i10, i11);
        int i12 = pointM76931c.x;
        int i13 = pointM76931c.y;
        return (d10 == -1.0d || d10 < 1.0d) ? videoCapabilities.isSizeSupported(i12, i13) : videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
    }

    /* JADX INFO: renamed from: f */
    public static MediaCodecInfo.CodecProfileLevel[] m76933f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i10 = 1024;
        } else if (iIntValue >= 120000000) {
            i10 = 512;
        } else if (iIntValue >= 60000000) {
            i10 = 256;
        } else if (iIntValue >= 30000000) {
            i10 = 128;
        } else if (iIntValue >= 18000000) {
            i10 = 64;
        } else if (iIntValue >= 12000000) {
            i10 = 32;
        } else if (iIntValue >= 7200000) {
            i10 = 16;
        } else if (iIntValue >= 3600000) {
            i10 = 8;
        } else if (iIntValue >= 1800000) {
            i10 = 4;
        } else {
            i10 = iIntValue >= 800000 ? 2 : 1;
        }
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i10;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* JADX INFO: renamed from: h */
    public static boolean m76934h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C15703m0.f83822a >= 19 && m76935i(codecCapabilities);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m76935i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX INFO: renamed from: q */
    public static boolean m76936q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C15703m0.f83822a >= 21 && m76937r(codecCapabilities);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m76937r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m76938s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C15703m0.f83822a >= 21 && m76939t(codecCapabilities);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m76939t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* JADX INFO: renamed from: x */
    public static boolean m76940x(String str) {
        return "audio/opus".equals(str);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m76941y(String str) {
        return C15703m0.f83825d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m76942z(String str) {
        if (C15703m0.f83822a > 22) {
            return false;
        }
        String str2 = C15703m0.f83825d;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public Point m76943b(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f80791d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m76931c(videoCapabilities, i10, i11);
    }

    /* JADX INFO: renamed from: e */
    public C19694i m76944e(C18822o1 c18822o1, C18822o1 c18822o2) {
        C18822o1 c18822o3;
        C18822o1 c18822o4;
        int i10 = !C15703m0.m80620c(c18822o1.f95614l, c18822o2.f95614l) ? 8 : 0;
        if (this.f80798k) {
            if (c18822o1.f95622t != c18822o2.f95622t) {
                i10 |= 1024;
            }
            if (!this.f80792e && (c18822o1.f95619q != c18822o2.f95619q || c18822o1.f95620r != c18822o2.f95620r)) {
                i10 |= 512;
            }
            if (!C15703m0.m80620c(c18822o1.f95626x, c18822o2.f95626x)) {
                i10 |= 2048;
            }
            if (m76941y(this.f80788a) && !c18822o1.m91417g(c18822o2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new C19694i(this.f80788a, c18822o1, c18822o2, c18822o1.m91417g(c18822o2) ? 3 : 2, 0);
            }
            c18822o3 = c18822o1;
            c18822o4 = c18822o2;
        } else {
            c18822o3 = c18822o1;
            c18822o4 = c18822o2;
            if (c18822o3.f95627y != c18822o4.f95627y) {
                i10 |= 4096;
            }
            if (c18822o3.f95628z != c18822o4.f95628z) {
                i10 |= 8192;
            }
            if (c18822o3.f95597A != c18822o4.f95597A) {
                i10 |= 16384;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.f80789b)) {
                Pair<Integer, Integer> pairM77075q = C14836v.m77075q(c18822o3);
                Pair<Integer, Integer> pairM77075q2 = C14836v.m77075q(c18822o4);
                if (pairM77075q != null && pairM77075q2 != null) {
                    int iIntValue = ((Integer) pairM77075q.first).intValue();
                    int iIntValue2 = ((Integer) pairM77075q2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C19694i(this.f80788a, c18822o3, c18822o4, 3, 0);
                    }
                }
            }
            if (!c18822o3.m91417g(c18822o4)) {
                i10 |= 32;
            }
            if (m76940x(this.f80789b)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new C19694i(this.f80788a, c18822o3, c18822o4, 1, 0);
            }
        }
        return new C19694i(this.f80788a, c18822o3, c18822o4, 0, i10);
    }

    /* JADX INFO: renamed from: g */
    public MediaCodecInfo.CodecProfileLevel[] m76945g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f80791d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: j */
    public boolean m76946j(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f80791d;
        if (codecCapabilities == null) {
            m76955w("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m76955w("channelCount.aCaps");
            return false;
        }
        if (m76930a(this.f80788a, this.f80789b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("channelCount.support, ");
        sb2.append(i10);
        m76955w(sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m76947k(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f80791d;
        if (codecCapabilities == null) {
            m76955w("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m76955w("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(31);
        sb2.append("sampleRate.support, ");
        sb2.append(i10);
        m76955w(sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m76948l(C18822o1 c18822o1) {
        Pair<Integer, Integer> pairM77075q;
        if (c18822o1.f95611i == null || (pairM77075q = C14836v.m77075q(c18822o1)) == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM77075q.first).intValue();
        int iIntValue2 = ((Integer) pairM77075q.second).intValue();
        if ("video/dolby-vision".equals(c18822o1.f95614l)) {
            if (!"video/avc".equals(this.f80789b)) {
                iIntValue = "video/hevc".equals(this.f80789b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f80798k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM76945g = m76945g();
        if (C15703m0.f83822a <= 23 && "video/x-vnd.on2.vp9".equals(this.f80789b) && codecProfileLevelArrM76945g.length == 0) {
            codecProfileLevelArrM76945g = m76933f(this.f80791d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM76945g) {
            if (codecProfileLevel.profile == iIntValue && codecProfileLevel.level >= iIntValue2) {
                return true;
            }
        }
        String str = c18822o1.f95611i;
        String str2 = this.f80790c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(str2).length());
        sb2.append("codec.profileLevel, ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        m76955w(sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m76949m(C18822o1 c18822o1) throws C14836v.c {
        int i10;
        int i11;
        int i12;
        if (!m76951o(c18822o1) || !m76948l(c18822o1)) {
            return false;
        }
        if (!this.f80798k) {
            return C15703m0.f83822a < 21 || (((i10 = c18822o1.f95628z) == -1 || m76947k(i10)) && ((i11 = c18822o1.f95627y) == -1 || m76946j(i11)));
        }
        int i13 = c18822o1.f95619q;
        if (i13 <= 0 || (i12 = c18822o1.f95620r) <= 0) {
            return true;
        }
        if (C15703m0.f83822a >= 21) {
            return m76953u(i13, i12, c18822o1.f95621s);
        }
        boolean z10 = i13 * i12 <= C14836v.m77054J();
        if (!z10) {
            int i14 = c18822o1.f95619q;
            int i15 = c18822o1.f95620r;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("legacyFrameSize, ");
            sb2.append(i14);
            sb2.append("x");
            sb2.append(i15);
            m76955w(sb2.toString());
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public boolean m76950n() {
        if (C15703m0.f83822a >= 29 && "video/x-vnd.on2.vp9".equals(this.f80789b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m76945g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m76951o(C18822o1 c18822o1) {
        return this.f80789b.equals(c18822o1.f95614l) || this.f80789b.equals(C14836v.m77071m(c18822o1));
    }

    /* JADX INFO: renamed from: p */
    public boolean m76952p(C18822o1 c18822o1) {
        if (this.f80798k) {
            return this.f80792e;
        }
        Pair<Integer, Integer> pairM77075q = C14836v.m77075q(c18822o1);
        return pairM77075q != null && ((Integer) pairM77075q.first).intValue() == 42;
    }

    public String toString() {
        return this.f80788a;
    }

    /* JADX INFO: renamed from: u */
    public boolean m76953u(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f80791d;
        if (codecCapabilities == null) {
            m76955w("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m76955w("sizeAndRate.vCaps");
            return false;
        }
        if (m76932d(videoCapabilities, i10, i11, d10)) {
            return true;
        }
        if (i10 < i11 && m76928A(this.f80788a) && m76932d(videoCapabilities, i11, i10, d10)) {
            StringBuilder sb2 = new StringBuilder(69);
            sb2.append("sizeAndRate.rotated, ");
            sb2.append(i10);
            sb2.append("x");
            sb2.append(i11);
            sb2.append("x");
            sb2.append(d10);
            m76954v(sb2.toString());
            return true;
        }
        StringBuilder sb3 = new StringBuilder(69);
        sb3.append("sizeAndRate.support, ");
        sb3.append(i10);
        sb3.append("x");
        sb3.append(i11);
        sb3.append("x");
        sb3.append(d10);
        m76955w(sb3.toString());
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final void m76954v(String str) {
        String str2 = this.f80788a;
        String str3 = this.f80789b;
        String str4 = C15703m0.f83826e;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb2.append("AssumedSupport [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append("] [");
        sb2.append(str4);
        sb2.append("]");
        C15710s.m80710b("MediaCodecInfo", sb2.toString());
    }

    /* JADX INFO: renamed from: w */
    public final void m76955w(String str) {
        String str2 = this.f80788a;
        String str3 = this.f80789b;
        String str4 = C15703m0.f83826e;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb2.append("NoSupport [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append("] [");
        sb2.append(str4);
        sb2.append("]");
        C15710s.m80710b("MediaCodecInfo", sb2.toString());
    }
}
