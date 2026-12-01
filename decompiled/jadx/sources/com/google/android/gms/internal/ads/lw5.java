package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class lw5 {

    /* JADX INFO: renamed from: m */
    public static final z64 f52308m = c74.m47670a(new z64() { // from class: com.google.android.gms.internal.ads.kw5
        @Override // com.google.android.gms.internal.ads.z64
        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Object mo46013k() {
            z64 z64Var = lw5.f52308m;
            return fd4.m49201g(y64.m58145a(m93.m52728w("ro.vendor.api_level")), 10);
        }
    });

    /* JADX INFO: renamed from: a */
    public final String f52309a;

    /* JADX INFO: renamed from: b */
    public final String f52310b;

    /* JADX INFO: renamed from: c */
    public final String f52311c;

    /* JADX INFO: renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f52312d;

    /* JADX INFO: renamed from: e */
    public final boolean f52313e;

    /* JADX INFO: renamed from: f */
    public final boolean f52314f;

    /* JADX INFO: renamed from: g */
    public final boolean f52315g;

    /* JADX INFO: renamed from: h */
    public final boolean f52316h;

    /* JADX INFO: renamed from: i */
    public final boolean f52317i;

    /* JADX INFO: renamed from: j */
    public int f52318j;

    /* JADX INFO: renamed from: k */
    public int f52319k;

    /* JADX INFO: renamed from: l */
    public float f52320l;

    public lw5(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        str.getClass();
        this.f52309a = str;
        this.f52310b = str2;
        this.f52311c = str3;
        this.f52312d = codecCapabilities;
        this.f52315g = z10;
        this.f52313e = z13;
        this.f52314f = z15;
        this.f52316h = z16;
        this.f52317i = C9676yh.m58224b(str2);
        this.f52320l = -3.4028235E38f;
        this.f52318j = -1;
        this.f52319k = -1;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX INFO: renamed from: a */
    public static lw5 m52501a(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15;
        boolean z16 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        boolean z17 = codecCapabilities != null && codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean z18 = codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback");
        if (Build.VERSION.SDK_INT < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z15 = false;
        } else {
            Integer num = (Integer) f52308m.mo46013k();
            if (num != null && num.intValue() <= 202604) {
                String str4 = Build.MANUFACTURER;
                if (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals("realme") || str4.equals("motorola") || str4.equals("LENOVO") || str4.equals("Fairphone")) {
                    z15 = false;
                }
            }
            z15 = true;
        }
        return new lw5(str, str2, str3, codecCapabilities, z10, z11, z12, z16, z17, z18, z15);
    }

    /* JADX INFO: renamed from: m */
    public static Point m52502m(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = m93.f52494a;
        return new Point((((i10 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i11 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m52503o(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointM52502m = m52502m(videoCapabilities, i10, i11);
        int i12 = pointM52502m.x;
        int i13 = pointM52502m.y;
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

    /* JADX INFO: renamed from: b */
    public final MediaCodecInfo.CodecProfileLevel[] m52504b() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52312d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m52505c(Context context, lv5 lv5Var) {
        int i10;
        int i11;
        if (!m52512j(lv5Var) || !m52513k(context, lv5Var, true) || !m52514l(lv5Var)) {
            return false;
        }
        if (this.f52317i) {
            int i12 = lv5Var.f52288w;
            if (i12 <= 0 || (i11 = lv5Var.f52289x) <= 0) {
                return true;
            }
            return m52509g(i12, i11, lv5Var.f52248A);
        }
        int i13 = lv5Var.f52258K;
        if (i13 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52312d;
            if (codecCapabilities == null) {
                m52515n("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                m52515n("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities.isSampleRateSupported(i13)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 20);
                sb2.append("sampleRate.support, ");
                sb2.append(i13);
                m52515n(sb2.toString());
                return false;
            }
        }
        int i14 = lv5Var.f52256I;
        if (i14 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.f52312d;
            if (codecCapabilities2 == null) {
                m52515n("channelCount.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                m52515n("channelCount.aCaps");
                return false;
            }
            String str = this.f52309a;
            String str2 = this.f52310b;
            int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
            if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                if ("audio/ac3".equals(str2)) {
                    i10 = 6;
                } else {
                    i10 = "audio/eac3".equals(str2) ? 16 : 30;
                }
                StringBuilder sb3 = new StringBuilder(str.length() + 32 + String.valueOf(maxInputChannelCount).length() + 4 + String.valueOf(i10).length() + 1);
                sb3.append("AssumedMaxChannelAdjustment: ");
                sb3.append(str);
                sb3.append(", [");
                sb3.append(maxInputChannelCount);
                sb3.append(" to ");
                sb3.append(i10);
                sb3.append("]");
                t82.m56035c("MediaCodecInfo", sb3.toString());
                maxInputChannelCount = i10;
            }
            if (maxInputChannelCount < i14) {
                StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 22);
                sb4.append("channelCount.support, ");
                sb4.append(i14);
                m52515n(sb4.toString());
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m52506d(Context context, lv5 lv5Var) {
        return m52512j(lv5Var) && m52513k(context, lv5Var, false) && m52514l(lv5Var);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m52507e(lv5 lv5Var) {
        if (this.f52317i) {
            return this.f52313e;
        }
        ar1 ar1VarM47255f = bs1.m47255f(lv5Var);
        return ar1VarM47255f != null && ar1VarM47255f.m46495c() && ar1VarM47255f.m46493a() == 42;
    }

    /* JADX INFO: renamed from: f */
    public final dj5 m52508f(lv5 lv5Var, lv5 lv5Var2) {
        lv5 lv5Var3;
        lv5 lv5Var4;
        int i10;
        String str = lv5Var.f52281p;
        String str2 = lv5Var2.f52281p;
        int i11 = true != Objects.equals(str, str2) ? 8 : 0;
        if (this.f52317i) {
            if (lv5Var.f52249B != lv5Var2.f52249B) {
                i11 |= 1024;
            }
            boolean z10 = (lv5Var.f52288w == lv5Var2.f52288w && lv5Var.f52289x == lv5Var2.f52289x) ? false : true;
            if (!this.f52313e && z10) {
                i11 |= 512;
            }
            y15 y15Var = lv5Var.f52254G;
            if ((!y15.m58063a(y15Var) || !y15.m58063a(lv5Var2.f52254G)) && !Objects.equals(y15Var, lv5Var2.f52254G)) {
                i11 |= 2048;
            }
            String str3 = this.f52309a;
            HashSet hashSet = C9371qa.f54885a;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str3) && !lv5Var.m52488d(lv5Var2)) {
                i11 |= 2;
            }
            int i12 = lv5Var.f52290y;
            if (i12 != -1 && (i10 = lv5Var.f52291z) != -1 && i12 == lv5Var2.f52290y && i10 == lv5Var2.f52291z && z10) {
                i11 |= 2;
            }
            if (i11 == 0 && Objects.equals(str2, "video/dolby-vision")) {
                Pair pairM47254e = bs1.m47254e(lv5Var);
                Pair pairM47254e2 = bs1.m47254e(lv5Var2);
                if (pairM47254e == null || pairM47254e2 == null || !((Integer) pairM47254e.first).equals(pairM47254e2.first)) {
                    i11 = 2;
                }
            }
            if (i11 == 0) {
                return new dj5(str3, lv5Var, lv5Var2, true == lv5Var.m52488d(lv5Var2) ? 3 : 2, 0);
            }
            lv5Var3 = lv5Var;
            lv5Var4 = lv5Var2;
        } else {
            lv5Var3 = lv5Var;
            lv5Var4 = lv5Var2;
            if (lv5Var3.f52256I != lv5Var4.f52256I) {
                i11 |= 4096;
            }
            if (lv5Var3.f52258K != lv5Var4.f52258K) {
                i11 |= 8192;
            }
            if (lv5Var3.f52259L != lv5Var4.f52259L) {
                i11 |= 16384;
            }
            if (i11 == 0) {
                String str4 = this.f52310b;
                if (str4.equals("audio/mp4a-latm") || str4.equals("audio/ac4")) {
                    Pair pairM47254e3 = bs1.m47254e(lv5Var3);
                    Pair pairM47254e4 = bs1.m47254e(lv5Var4);
                    if (pairM47254e3 != null && pairM47254e4 != null) {
                        int iIntValue = ((Integer) pairM47254e3.first).intValue();
                        int iIntValue2 = ((Integer) pairM47254e4.first).intValue();
                        if (iIntValue == 42 && iIntValue2 == 42) {
                            return new dj5(this.f52309a, lv5Var3, lv5Var4, 3, 0);
                        }
                        if (str4.equals("audio/ac4") && pairM47254e3.equals(pairM47254e4)) {
                            return new dj5(this.f52309a, lv5Var3, lv5Var4, 3, 0);
                        }
                    }
                }
            }
            if (i11 == 0) {
                String str5 = this.f52310b;
                if (str5.equals("audio/eac3-joc") || str5.equals("audio/eac3")) {
                    return new dj5(this.f52309a, lv5Var3, lv5Var4, 3, 0);
                }
            }
            if (!lv5Var3.m52488d(lv5Var4)) {
                i11 |= 32;
            }
            if ("audio/opus".equals(this.f52310b)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new dj5(this.f52309a, lv5Var3, lv5Var4, 1, 0);
            }
        }
        return new dj5(this.f52309a, lv5Var3, lv5Var4, 0, i11);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX INFO: renamed from: g */
    public final boolean m52509g(int i10, int i11, double d10) {
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52312d;
        if (codecCapabilities == null) {
            m52515n("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m52515n("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iM54036a = ow5.m54036a(videoCapabilities, i10, i11, d10);
            if (iM54036a != 2) {
                if (iM54036a == 1) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20 + String.valueOf(i11).length() + 1 + String.valueOf(d10).length());
                    sb2.append("sizeAndRate.cover, ");
                    sb2.append(i10);
                    sb2.append("x");
                    sb2.append(i11);
                    sb2.append("@");
                    sb2.append(d10);
                    m52515n(sb2.toString());
                    return false;
                }
                if (!m52503o(videoCapabilities, i10, i11, d10)) {
                    if (i10 < i11) {
                        str = this.f52309a;
                        HashSet hashSet = C9371qa.f54885a;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 22 + String.valueOf(i11).length() + 1 + String.valueOf(d10).length());
                            sb3.append("sizeAndRate.rotated, ");
                            sb3.append(i10);
                            sb3.append("x");
                            sb3.append(i11);
                            sb3.append("@");
                            sb3.append(d10);
                            String string = sb3.toString();
                            String str2 = this.f52310b;
                            int length = str.length();
                            String str3 = m93.f52494a;
                            int length2 = String.valueOf(str2).length();
                            StringBuilder sb4 = new StringBuilder(string.length() + 19 + length + 2 + length2 + 3 + String.valueOf(str3).length() + 1);
                            sb4.append("AssumedSupport [");
                            sb4.append(string);
                            sb4.append("] [");
                            sb4.append(str);
                            sb4.append(", ");
                            sb4.append(str2);
                            sb4.append("] [");
                            sb4.append(str3);
                            sb4.append("]");
                            t82.m56033a("MediaCodecInfo", sb4.toString());
                        } else {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(i10).length() + 22 + String.valueOf(i11).length() + 1 + String.valueOf(d10).length());
                            sb5.append("sizeAndRate.rotated, ");
                            sb5.append(i10);
                            sb5.append("x");
                            sb5.append(i11);
                            sb5.append("@");
                            sb5.append(d10);
                            String string2 = sb5.toString();
                            String str4 = this.f52310b;
                            int length3 = str.length();
                            String str5 = m93.f52494a;
                            int length4 = String.valueOf(str4).length();
                            StringBuilder sb6 = new StringBuilder(string2.length() + 19 + length3 + 2 + length4 + 3 + String.valueOf(str5).length() + 1);
                            sb6.append("AssumedSupport [");
                            sb6.append(string2);
                            sb6.append("] [");
                            sb6.append(str);
                            sb6.append(", ");
                            sb6.append(str4);
                            sb6.append("] [");
                            sb6.append(str5);
                            sb6.append("]");
                            t82.m56033a("MediaCodecInfo", sb6.toString());
                        }
                    }
                    StringBuilder sb7 = new StringBuilder(String.valueOf(i10).length() + 22 + String.valueOf(i11).length() + 1 + String.valueOf(d10).length());
                    sb7.append("sizeAndRate.support, ");
                    sb7.append(i10);
                    sb7.append("x");
                    sb7.append(i11);
                    sb7.append("@");
                    sb7.append(d10);
                    m52515n(sb7.toString());
                    return false;
                }
            }
        } else if (!m52503o(videoCapabilities, i10, i11, d10)) {
            if (i10 < i11) {
                str = this.f52309a;
                HashSet hashSet2 = C9371qa.f54885a;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && m52503o(videoCapabilities, i11, i10, d10)) {
                    StringBuilder sb8 = new StringBuilder(String.valueOf(i10).length() + 22 + String.valueOf(i11).length() + 1 + String.valueOf(d10).length());
                    sb8.append("sizeAndRate.rotated, ");
                    sb8.append(i10);
                    sb8.append("x");
                    sb8.append(i11);
                    sb8.append("@");
                    sb8.append(d10);
                    String string3 = sb8.toString();
                    String str6 = this.f52310b;
                    int length5 = str.length();
                    String str7 = m93.f52494a;
                    int length6 = String.valueOf(str6).length();
                    StringBuilder sb9 = new StringBuilder(string3.length() + 19 + length5 + 2 + length6 + 3 + String.valueOf(str7).length() + 1);
                    sb9.append("AssumedSupport [");
                    sb9.append(string3);
                    sb9.append("] [");
                    sb9.append(str);
                    sb9.append(", ");
                    sb9.append(str6);
                    sb9.append("] [");
                    sb9.append(str7);
                    sb9.append("]");
                    t82.m56033a("MediaCodecInfo", sb9.toString());
                }
            }
            StringBuilder sb10 = new StringBuilder(String.valueOf(i10).length() + 22 + String.valueOf(i11).length() + 1 + String.valueOf(d10).length());
            sb10.append("sizeAndRate.support, ");
            sb10.append(i10);
            sb10.append("x");
            sb10.append(i11);
            sb10.append("@");
            sb10.append(d10);
            m52515n(sb10.toString());
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final float m52510h(int i10, int i11) {
        if (!this.f52317i) {
            return -3.4028235E38f;
        }
        float f10 = this.f52320l;
        if (f10 != -3.4028235E38f && this.f52318j == i10 && this.f52319k == i11) {
            return f10;
        }
        float f11 = 1024.0f;
        if (!m52509g(i10, i11, 1024.0d)) {
            float f12 = LlmConfig.TEMPERATURE_MIN;
            while (true) {
                float f13 = f11 - f12;
                if (Math.abs(f13) <= 5.0f) {
                    break;
                }
                float f14 = (f13 / 2.0f) + f12;
                boolean zM52509g = m52509g(i10, i11, f14);
                if (true == zM52509g) {
                    f12 = f14;
                }
                if (true != zM52509g) {
                    f11 = f14;
                }
            }
            f11 = f12;
        }
        this.f52320l = f11;
        this.f52318j = i10;
        this.f52319k = i11;
        return f11;
    }

    /* JADX INFO: renamed from: i */
    public final Point m52511i(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52312d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m52502m(videoCapabilities, i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m52512j(lv5 lv5Var) {
        String str = this.f52310b;
        return str.equals(lv5Var.f52281p) || str.equals(ex5.m48957g(lv5Var));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX INFO: renamed from: k */
    public final boolean m52513k(Context context, lv5 lv5Var, boolean z10) {
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        ar1 ar1VarM47255f = bs1.m47255f(lv5Var);
        String str = lv5Var.f52281p;
        if (str != null && str.equals("video/mv-hevc")) {
            String strM58230h = C9676yh.m58230h(this.f52311c);
            if (strM58230h.equals("video/mv-hevc")) {
                return true;
            }
            if (strM58230h.equals("video/hevc")) {
                HashMap map = ex5.f47213a;
                String strM49619k = g54.m49619k(lv5Var.f52284s);
                if (strM49619k == null) {
                    ar1VarM47255f = null;
                } else {
                    String strTrim = strM49619k.trim();
                    String str2 = m93.f52494a;
                    ar1VarM47255f = bs1.m47256g(strM49619k, strTrim.split("\\.", -1), lv5Var.f52254G);
                }
            }
        }
        if (ar1VarM47255f == null) {
            return true;
        }
        if (!ar1VarM47255f.m46495c()) {
            return false;
        }
        int iM46493a = ar1VarM47255f.m46493a();
        int iM46494b = ar1VarM47255f.m46494b();
        int i10 = 8;
        if ("video/dolby-vision".equals(str)) {
            String str3 = this.f52310b;
            int iHashCode = str3.hashCode();
            if (iHashCode != -1662735862) {
                if (iHashCode != -1662541442) {
                    if (iHashCode == 1331836730 && str3.equals("video/avc")) {
                        iM46494b = 0;
                        iM46493a = 8;
                    }
                } else if (str3.equals("video/hevc")) {
                    iM46494b = 0;
                    iM46493a = 2;
                }
            } else if (str3.equals("video/av01")) {
                iM46494b = 0;
                iM46493a = 2;
            }
        }
        if (!this.f52317i && !this.f52310b.equals("audio/ac4") && iM46493a != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM52504b = m52504b();
        String str4 = this.f52310b;
        if (str4.equals("audio/ac4") && codecProfileLevelArrM52504b.length == 0) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52312d;
            if (codecCapabilities != null && (audioCapabilities = codecCapabilities.getAudioCapabilities()) != null && audioCapabilities.getMaxInputChannelCount() > 18) {
                i10 = 16;
            }
            codecProfileLevelArrM52504b = m93.m52724s(context) ? new MediaCodecInfo.CodecProfileLevel[]{ex5.m48956f(1026, i10)} : new MediaCodecInfo.CodecProfileLevel[]{ex5.m48956f(BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, i10), ex5.m48956f(513, i10), ex5.m48956f(514, i10), ex5.m48956f(1026, i10), ex5.m48956f(1028, i10)};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM52504b) {
            if (codecProfileLevel.profile == iM46493a && (codecProfileLevel.level >= iM46494b || !z10)) {
                HashSet hashSet = C9371qa.f54885a;
                if ("video/hevc".equals(str4) && iM46493a == 2) {
                    String str5 = Build.DEVICE;
                    if ("sailfish".equals(str5) || "marlin".equals(str5)) {
                    }
                }
                return true;
            }
        }
        String str6 = lv5Var.f52276k;
        String str7 = this.f52311c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 22 + str7.length());
        sb2.append("codec.profileLevel, ");
        sb2.append(str6);
        sb2.append(", ");
        sb2.append(str7);
        m52515n(sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m52514l(lv5 lv5Var) {
        return (Objects.equals(lv5Var.f52281p, "audio/flac") && lv5Var.f52259L == 22 && Build.VERSION.SDK_INT < 34 && this.f52309a.equals("c2.android.flac.decoder")) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public final void m52515n(String str) {
        String str2 = m93.f52494a;
        String str3 = this.f52310b;
        int length = String.valueOf(str3).length();
        int length2 = String.valueOf(str2).length();
        int length3 = str.length();
        String str4 = this.f52309a;
        StringBuilder sb2 = new StringBuilder(length3 + 14 + str4.length() + 2 + length + 3 + length2 + 1);
        sb2.append("NoSupport [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(str4);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append("] [");
        sb2.append(str2);
        sb2.append("]");
        t82.m56033a("MediaCodecInfo", sb2.toString());
    }

    public final String toString() {
        return this.f52309a;
    }
}
