package p413jc;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.component.utils.SystemUtil;
import com.qix.library.sdk.BTConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kg.AbstractC15407z;
import md.C15954c;
import okhttp3.internal.http2.Http2Connection;
import p416jg.C14880c;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15714w;
import p640tb.C18822o1;

/* JADX INFO: renamed from: jc.v */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"InlinedApi"})
public final class C14836v {

    /* JADX INFO: renamed from: a */
    public static final Pattern f80878a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b */
    public static final HashMap<b, List<C14828n>> f80879b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public static int f80880c = -1;

    /* JADX INFO: renamed from: jc.v$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f80881a;

        /* JADX INFO: renamed from: b */
        public final boolean f80882b;

        /* JADX INFO: renamed from: c */
        public final boolean f80883c;

        public b(String str, boolean z10, boolean z11) {
            this.f80881a = str;
            this.f80882b = z10;
            this.f80883c = z11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.f80881a, bVar.f80881a) && this.f80882b == bVar.f80882b && this.f80883c == bVar.f80883c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f80881a.hashCode() + 31) * 31) + (this.f80882b ? 1231 : 1237)) * 31) + (this.f80883c ? 1231 : 1237);
        }
    }

    /* JADX INFO: renamed from: jc.v$c */
    public static class c extends Exception {
        public c(Throwable th2) {
            super("Failed to query underlying media codecs", th2);
        }
    }

    /* JADX INFO: renamed from: jc.v$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        MediaCodecInfo mo77085a(int i10);

        /* JADX INFO: renamed from: b */
        boolean mo77086b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: c */
        boolean mo77087c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: d */
        int mo77088d();

        /* JADX INFO: renamed from: e */
        boolean mo77089e();
    }

    /* JADX INFO: renamed from: jc.v$e */
    public static final class e implements d {
        public e() {
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: a */
        public MediaCodecInfo mo77085a(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: b */
        public boolean mo77086b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: c */
        public boolean mo77087c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: d */
        public int mo77088d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: e */
        public boolean mo77089e() {
            return false;
        }
    }

    /* JADX INFO: renamed from: jc.v$f */
    public static final class f implements d {

        /* JADX INFO: renamed from: a */
        public final int f80884a;

        /* JADX INFO: renamed from: b */
        public MediaCodecInfo[] f80885b;

        public f(boolean z10, boolean z11) {
            this.f80884a = (z10 || z11) ? 1 : 0;
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: a */
        public MediaCodecInfo mo77085a(int i10) {
            m77090f();
            return this.f80885b[i10];
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: b */
        public boolean mo77086b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: c */
        public boolean mo77087c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: d */
        public int mo77088d() {
            m77090f();
            return this.f80885b.length;
        }

        @Override // p413jc.C14836v.d
        /* JADX INFO: renamed from: e */
        public boolean mo77089e() {
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final void m77090f() {
            if (this.f80885b == null) {
                this.f80885b = new MediaCodecList(this.f80884a).getCodecInfos();
            }
        }
    }

    /* JADX INFO: renamed from: jc.v$g */
    public interface g<T> {
        /* JADX INFO: renamed from: a */
        int mo77044a(T t10);
    }

    /* JADX INFO: renamed from: A */
    public static boolean m77045A(MediaCodecInfo mediaCodecInfo) {
        return C15703m0.f83822a >= 29 && m77046B(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m77046B(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* JADX INFO: renamed from: C */
    public static boolean m77047C(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z10 && str.endsWith(".secure"))) {
            return false;
        }
        int i10 = C15703m0.f83822a;
        if (i10 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i10 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = C15703m0.f83823b;
            if ("a70".equals(str3) || ("Xiaomi".equals(C15703m0.f83824c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i10 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = C15703m0.f83823b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i10 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = C15703m0.f83823b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i10 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C15703m0.f83824c))) {
            String str6 = C15703m0.f83823b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i10 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C15703m0.f83824c)) {
            String str7 = C15703m0.f83823b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i10 <= 19 && C15703m0.f83823b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i10 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m77048D(MediaCodecInfo mediaCodecInfo, String str) {
        return C15703m0.f83822a >= 29 ? m77049E(mediaCodecInfo) : !m77050F(mediaCodecInfo, str);
    }

    /* JADX INFO: renamed from: E */
    public static boolean m77049E(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* JADX INFO: renamed from: F */
    public static boolean m77050F(MediaCodecInfo mediaCodecInfo, String str) {
        if (C15703m0.f83822a >= 29) {
            return m77051G(mediaCodecInfo);
        }
        if (C15714w.m80739l(str)) {
            return true;
        }
        String strM77251e = C14880c.m77251e(mediaCodecInfo.getName());
        if (strM77251e.startsWith("arc.")) {
            return false;
        }
        return strM77251e.startsWith("omx.google.") || strM77251e.startsWith("omx.ffmpeg.") || (strM77251e.startsWith("omx.sec.") && strM77251e.contains(".sw.")) || strM77251e.equals("omx.qcom.video.decoder.hevcswvdec") || strM77251e.startsWith("c2.android.") || strM77251e.startsWith("c2.google.") || !(strM77251e.startsWith("omx.") || strM77251e.startsWith("c2."));
    }

    /* JADX INFO: renamed from: G */
    public static boolean m77051G(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* JADX INFO: renamed from: H */
    public static boolean m77052H(MediaCodecInfo mediaCodecInfo) {
        if (C15703m0.f83822a >= 29) {
            return m77053I(mediaCodecInfo);
        }
        String strM77251e = C14880c.m77251e(mediaCodecInfo.getName());
        return (strM77251e.startsWith("omx.google.") || strM77251e.startsWith("c2.android.") || strM77251e.startsWith("c2.google.")) ? false : true;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m77053I(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: renamed from: J */
    public static int m77054J() throws c {
        if (f80880c == -1) {
            int iMax = 0;
            C14828n c14828nM77076r = m77076r("video/avc", false, false);
            if (c14828nM77076r != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM76945g = c14828nM77076r.m76945g();
                int length = codecProfileLevelArrM76945g.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(m77066h(codecProfileLevelArrM76945g[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, C15703m0.f83822a >= 21 ? 345600 : 172800);
            }
            f80880c = iMax;
        }
        return f80880c;
    }

    /* JADX INFO: renamed from: K */
    public static int m77055K(int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 20;
            if (i10 != 20) {
                i11 = 23;
                if (i10 != 23) {
                    i11 = 29;
                    if (i10 != 29) {
                        i11 = 39;
                        if (i10 != 39) {
                            i11 = 42;
                            if (i10 != 42) {
                                switch (i10) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: L */
    public static <T> void m77056L(List<T> list, final g<T> gVar) {
        Collections.sort(list, new Comparator() { // from class: jc.u
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C14836v.m77059a(gVar, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: M */
    public static int m77057M(int i10) {
        if (i10 == 10) {
            return 1;
        }
        if (i10 == 11) {
            return 2;
        }
        if (i10 == 20) {
            return 4;
        }
        if (i10 == 21) {
            return 8;
        }
        if (i10 == 30) {
            return 16;
        }
        if (i10 == 31) {
            return 32;
        }
        if (i10 == 40) {
            return 64;
        }
        if (i10 == 41) {
            return 128;
        }
        if (i10 == 50) {
            return 256;
        }
        if (i10 == 51) {
            return 512;
        }
        switch (i10) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: N */
    public static int m77058N(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 8;
        }
        return 4;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m77059a(g gVar, Object obj, Object obj2) {
        return gVar.mo77044a(obj2) - gVar.mo77044a(obj);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m77060b(C14828n c14828n) {
        String str = c14828n.f80788a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (C15703m0.f83822a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m77061c(C14828n c14828n) {
        return c14828n.f80788a.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m77062d(C18822o1 c18822o1, C14828n c14828n) {
        try {
            return c14828n.m76949m(c18822o1) ? 1 : 0;
        } catch (c unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m77063e(String str, List<C14828n> list) {
        if ("audio/raw".equals(str)) {
            if (C15703m0.f83822a < 26 && C15703m0.f83823b.equals("R9") && list.size() == 1 && list.get(0).f80788a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(C14828n.m76929B("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m77056L(list, new g() { // from class: jc.r
                @Override // p413jc.C14836v.g
                /* JADX INFO: renamed from: a */
                public final int mo77044a(Object obj) {
                    return C14836v.m77060b((C14828n) obj);
                }
            });
        }
        int i10 = C15703m0.f83822a;
        if (i10 < 21 && list.size() > 1) {
            String str2 = list.get(0).f80788a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m77056L(list, new g() { // from class: jc.s
                    @Override // p413jc.C14836v.g
                    /* JADX INFO: renamed from: a */
                    public final int mo77044a(Object obj) {
                        return C14836v.m77061c((C14828n) obj);
                    }
                });
            }
        }
        if (i10 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f80788a)) {
            return;
        }
        list.add(list.remove(0));
    }

    /* JADX INFO: renamed from: f */
    public static int m77064f(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return RouteGuideParams.EnlargeMapHideType.HIDE_FRONT;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return BmLocated.ALIGN_BOTTOM;
            case 22:
                return BmLocated.ALIGN_LEFT;
            case 23:
                return BmLocated.ALIGN_RIGHT;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m77065g(int i10) {
        switch (i10) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i10) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i10) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i10) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i10) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m77066h(int i10) {
        if (i10 == 1 || i10 == 2) {
            return 25344;
        }
        switch (i10) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return BmLocated.ALIGN_BOTTOM;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return BmLocated.ALIGN_RIGHT_TOP;
            case 131072:
            case RouteGuideParams.EnlargeMapHideType.HIDE_FRONT /* 262144 */:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m77067i(int i10) {
        if (i10 == 66) {
            return 1;
        }
        if (i10 == 77) {
            return 2;
        }
        if (i10 == 88) {
            return 4;
        }
        if (i10 == 100) {
            return 8;
        }
        if (i10 == 110) {
            return 16;
        }
        if (i10 != 122) {
            return i10 != 244 ? -1 : 64;
        }
        return 32;
    }

    /* JADX INFO: renamed from: j */
    public static Integer m77068j(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return 128;
            case "09":
                return 256;
            case "10":
                return 512;
            case "11":
                return 1024;
            case "12":
                return 2048;
            case "13":
                return 4096;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static Integer m77069k(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return 128;
            case "08":
                return 256;
            case "09":
                return 512;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static Pair<Integer, Integer> m77070l(String str, String[] strArr) {
        int iM77055K;
        if (strArr.length != 3) {
            String strValueOf = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf) : new String("Ignoring malformed MP4A codec string: "));
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(C15714w.m80733f(Integer.parseInt(strArr[1], 16))) && (iM77055K = m77055K(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iM77055K), 0);
            }
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf2) : new String("Ignoring malformed MP4A codec string: "));
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static String m77071m(C18822o1 c18822o1) {
        Pair<Integer, Integer> pairM77075q;
        if ("audio/eac3-joc".equals(c18822o1.f95614l)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(c18822o1.f95614l) || (pairM77075q = m77075q(c18822o1)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairM77075q.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static Pair<Integer, Integer> m77072n(String str, String[] strArr, C15954c c15954c) {
        int i10;
        if (strArr.length < 4) {
            String strValueOf = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
        int i11 = 1;
        try {
            int i12 = Integer.parseInt(strArr[1]);
            int i13 = Integer.parseInt(strArr[2].substring(0, 2));
            int i14 = Integer.parseInt(strArr[3]);
            if (i12 != 0) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown AV1 profile: ");
                sb2.append(i12);
                C15710s.m80717i("MediaCodecUtil", sb2.toString());
                return null;
            }
            if (i14 != 8 && i14 != 10) {
                StringBuilder sb3 = new StringBuilder(34);
                sb3.append("Unknown AV1 bit depth: ");
                sb3.append(i14);
                C15710s.m80717i("MediaCodecUtil", sb3.toString());
                return null;
            }
            if (i14 != 8) {
                i11 = (c15954c == null || !(c15954c.f84497d != null || (i10 = c15954c.f84496c) == 7 || i10 == 6)) ? 2 : 4096;
            }
            int iM77064f = m77064f(i13);
            if (iM77064f != -1) {
                return new Pair<>(Integer.valueOf(i11), Integer.valueOf(iM77064f));
            }
            StringBuilder sb4 = new StringBuilder(30);
            sb4.append("Unknown AV1 level: ");
            sb4.append(i13);
            C15710s.m80717i("MediaCodecUtil", sb4.toString());
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf2) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public static Pair<Integer, Integer> m77073o(String str, String[] strArr) {
        int i10;
        int i11;
        if (strArr.length < 2) {
            String strValueOf = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i10 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    String strValueOf2 = String.valueOf(str);
                    C15710s.m80717i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf2) : new String("Ignoring malformed AVC codec string: "));
                    return null;
                }
                int i12 = Integer.parseInt(strArr[1]);
                i10 = Integer.parseInt(strArr[2]);
                i11 = i12;
            }
            int iM77067i = m77067i(i11);
            if (iM77067i == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown AVC profile: ");
                sb2.append(i11);
                C15710s.m80717i("MediaCodecUtil", sb2.toString());
                return null;
            }
            int iM77065g = m77065g(i10);
            if (iM77065g != -1) {
                return new Pair<>(Integer.valueOf(iM77067i), Integer.valueOf(iM77065g));
            }
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Unknown AVC level: ");
            sb3.append(i10);
            C15710s.m80717i("MediaCodecUtil", sb3.toString());
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf3 = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf3.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf3) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m77074p(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static Pair<Integer, Integer> m77075q(C18822o1 c18822o1) {
        String str = c18822o1.f95611i;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(c18822o1.f95614l)) {
            return m77081w(c18822o1.f95611i, strArrSplit);
        }
        byte b10 = 0;
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b10 = -1;
                }
                break;
            case 3006243:
                b10 = !str2.equals("avc1") ? (byte) -1 : (byte) 1;
                break;
            case 3006244:
                b10 = !str2.equals("avc2") ? (byte) -1 : (byte) 2;
                break;
            case 3199032:
                b10 = !str2.equals("hev1") ? (byte) -1 : (byte) 3;
                break;
            case 3214780:
                b10 = !str2.equals("hvc1") ? (byte) -1 : (byte) 4;
                break;
            case 3356560:
                b10 = !str2.equals("mp4a") ? (byte) -1 : (byte) 5;
                break;
            case 3624515:
                b10 = !str2.equals("vp09") ? (byte) -1 : (byte) 6;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return m77072n(c18822o1.f95611i, strArrSplit, c18822o1.f95626x);
            case 1:
            case 2:
                return m77073o(c18822o1.f95611i, strArrSplit);
            case 3:
            case 4:
                return m77082x(c18822o1.f95611i, strArrSplit);
            case 5:
                return m77070l(c18822o1.f95611i, strArrSplit);
            case 6:
                return m77083y(c18822o1.f95611i, strArrSplit);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static C14828n m77076r(String str, boolean z10, boolean z11) throws c {
        List<C14828n> listM77077s = m77077s(str, z10, z11);
        if (listM77077s.isEmpty()) {
            return null;
        }
        return listM77077s.get(0);
    }

    /* JADX INFO: renamed from: s */
    public static synchronized List<C14828n> m77077s(String str, boolean z10, boolean z11) throws c {
        try {
            b bVar = new b(str, z10, z11);
            HashMap<b, List<C14828n>> map = f80879b;
            List<C14828n> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            int i10 = C15703m0.f83822a;
            ArrayList<C14828n> arrayListM77078t = m77078t(bVar, i10 >= 21 ? new f(z10, z11) : new e());
            if (z10 && arrayListM77078t.isEmpty() && 21 <= i10 && i10 <= 23) {
                arrayListM77078t = m77078t(bVar, new e());
                if (!arrayListM77078t.isEmpty()) {
                    String str2 = arrayListM77078t.get(0).f80788a;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                    sb2.append("MediaCodecList API didn't list secure decoder for: ");
                    sb2.append(str);
                    sb2.append(". Assuming: ");
                    sb2.append(str2);
                    C15710s.m80717i("MediaCodecUtil", sb2.toString());
                }
            }
            m77063e(str, arrayListM77078t);
            AbstractC15407z abstractC15407zM79735w = AbstractC15407z.m79735w(arrayListM77078t);
            map.put(bVar, abstractC15407zM79735w);
            return abstractC15407zM79735w;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[PHI: r16
      0x008b: PHI (r16v9 boolean) = (r16v5 boolean), (r16v11 boolean) binds: [B:41:0x009c, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9 A[Catch: Exception -> 0x015e, TRY_ENTER, TryCatch #2 {Exception -> 0x015e, blocks: (B:3:0x0008, B:5:0x001b, B:68:0x0124, B:8:0x002b, B:11:0x0036, B:62:0x00f1, B:65:0x00f9, B:67:0x00ff, B:69:0x012a, B:70:0x015c), top: B:79:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x012a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: t */
    public static ArrayList<C14828n> m77078t(b bVar, d dVar) throws c {
        int i10;
        boolean z10;
        boolean z11;
        try {
            ArrayList<C14828n> arrayList = new ArrayList<>();
            String str = bVar.f80881a;
            int iMo77088d = dVar.mo77088d();
            boolean zMo77089e = dVar.mo77089e();
            int i11 = 0;
            while (i11 < iMo77088d) {
                MediaCodecInfo mediaCodecInfoMo77085a = dVar.mo77085a(i11);
                if (m77045A(mediaCodecInfoMo77085a)) {
                    z10 = zMo77089e;
                    i10 = i11;
                } else {
                    String name = mediaCodecInfoMo77085a.getName();
                    if (m77047C(mediaCodecInfoMo77085a, name, zMo77089e, str)) {
                        int i12 = i11;
                        String strM77074p = m77074p(mediaCodecInfoMo77085a, name, str);
                        if (strM77074p == null) {
                            z10 = zMo77089e;
                            i10 = i12;
                        } else {
                            boolean z12 = zMo77089e;
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoMo77085a.getCapabilitiesForType(strM77074p);
                                boolean zMo77086b = dVar.mo77086b("tunneled-playback", strM77074p, capabilitiesForType);
                                boolean zMo77087c = dVar.mo77087c("tunneled-playback", strM77074p, capabilitiesForType);
                                boolean z13 = bVar.f80883c;
                                if ((z13 || !zMo77087c) && (!z13 || zMo77086b)) {
                                    boolean zMo77086b2 = dVar.mo77086b("secure-playback", strM77074p, capabilitiesForType);
                                    boolean zMo77087c2 = dVar.mo77087c("secure-playback", strM77074p, capabilitiesForType);
                                    boolean z14 = bVar.f80882b;
                                    if ((z14 || !zMo77087c2) && (!z14 || zMo77086b2)) {
                                        try {
                                            boolean zM77048D = m77048D(mediaCodecInfoMo77085a, str);
                                            try {
                                                boolean zM77050F = m77050F(mediaCodecInfoMo77085a, str);
                                                boolean zM77052H = m77052H(mediaCodecInfoMo77085a);
                                                if (z12) {
                                                    z11 = zM77052H;
                                                    if (bVar.f80882b == zMo77086b2) {
                                                        z10 = z12;
                                                        boolean z15 = z11;
                                                        i10 = i12;
                                                        try {
                                                            arrayList.add(C14828n.m76929B(name, str, strM77074p, capabilitiesForType, zM77048D, zM77050F, z15, false, false));
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            if (C15703m0.f83822a <= 23) {
                                                            }
                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(r6).length() + 25 + strM77074p.length());
                                                            sb2.append("Failed to query codec ");
                                                            sb2.append(r6);
                                                            sb2.append(" (");
                                                            sb2.append(strM77074p);
                                                            sb2.append(")");
                                                            C15710s.m80711c("MediaCodecUtil", sb2.toString());
                                                            throw e;
                                                        }
                                                    }
                                                } else {
                                                    z11 = zM77052H;
                                                }
                                                if (!z12) {
                                                    try {
                                                        if (!bVar.f80882b) {
                                                            z10 = z12;
                                                            boolean z16 = z11;
                                                            i10 = i12;
                                                            arrayList.add(C14828n.m76929B(name, str, strM77074p, capabilitiesForType, zM77048D, zM77050F, z16, false, false));
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        i10 = i12;
                                                        z10 = z12;
                                                        if (C15703m0.f83822a <= 23) {
                                                        }
                                                        StringBuilder sb3 = new StringBuilder(String.valueOf(r6).length() + 25 + strM77074p.length());
                                                        sb3.append("Failed to query codec ");
                                                        sb3.append(r6);
                                                        sb3.append(" (");
                                                        sb3.append(strM77074p);
                                                        sb3.append(")");
                                                        C15710s.m80711c("MediaCodecUtil", sb3.toString());
                                                        throw e;
                                                    }
                                                }
                                                z10 = z12;
                                                boolean z17 = z11;
                                                i10 = i12;
                                                if (!z10 && zMo77086b2) {
                                                    try {
                                                        arrayList.add(C14828n.m76929B(String.valueOf(name).concat(".secure"), str, strM77074p, capabilitiesForType, zM77048D, zM77050F, z17, false, true));
                                                        break;
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        if (C15703m0.f83822a <= 23 || arrayList.isEmpty()) {
                                                            StringBuilder sb4 = new StringBuilder(String.valueOf(r6).length() + 25 + strM77074p.length());
                                                            sb4.append("Failed to query codec ");
                                                            sb4.append(r6);
                                                            sb4.append(" (");
                                                            sb4.append(strM77074p);
                                                            sb4.append(")");
                                                            C15710s.m80711c("MediaCodecUtil", sb4.toString());
                                                            throw e;
                                                        }
                                                        StringBuilder sb5 = new StringBuilder(String.valueOf(r6).length() + 46);
                                                        sb5.append("Skipping codec ");
                                                        sb5.append(name);
                                                        sb5.append(" (failed to query capabilities)");
                                                        C15710s.m80711c("MediaCodecUtil", sb5.toString());
                                                        i11 = i10 + 1;
                                                        zMo77089e = z10;
                                                    }
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                i10 = i12;
                                                z10 = z12;
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            z10 = z12;
                                            i10 = i12;
                                        }
                                    } else {
                                        i10 = i12;
                                        z10 = z12;
                                    }
                                } else {
                                    i10 = i12;
                                    z10 = z12;
                                }
                            } catch (Exception e15) {
                                e = e15;
                                i10 = i12;
                                z10 = z12;
                            }
                        }
                    } else {
                        z10 = zMo77089e;
                        i10 = i11;
                    }
                }
                i11 = i10 + 1;
                zMo77089e = z10;
            }
            return arrayList;
        } catch (Exception e16) {
            throw new c(e16);
        }
    }

    /* JADX INFO: renamed from: u */
    public static List<C14828n> m77079u(List<C14828n> list, final C18822o1 c18822o1) {
        ArrayList arrayList = new ArrayList(list);
        m77056L(arrayList, new g() { // from class: jc.t
            @Override // p413jc.C14836v.g
            /* JADX INFO: renamed from: a */
            public final int mo77044a(Object obj) {
                return C14836v.m77062d(c18822o1, (C14828n) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public static C14828n m77080v() throws c {
        return m77076r("audio/raw", false, false);
    }

    /* JADX INFO: renamed from: w */
    public static Pair<Integer, Integer> m77081w(String str, String[] strArr) {
        if (strArr.length < 3) {
            String strValueOf = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        Matcher matcher = f80878a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String strValueOf2 = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf2) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM77069k = m77069k(strGroup);
        if (numM77069k == null) {
            String strValueOf3 = String.valueOf(strGroup);
            C15710s.m80717i("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown Dolby Vision profile string: ".concat(strValueOf3) : new String("Unknown Dolby Vision profile string: "));
            return null;
        }
        String str2 = strArr[2];
        Integer numM77068j = m77068j(str2);
        if (numM77068j != null) {
            return new Pair<>(numM77069k, numM77068j);
        }
        String strValueOf4 = String.valueOf(str2);
        C15710s.m80717i("MediaCodecUtil", strValueOf4.length() != 0 ? "Unknown Dolby Vision level string: ".concat(strValueOf4) : new String("Unknown Dolby Vision level string: "));
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static Pair<Integer, Integer> m77082x(String str, String[] strArr) {
        if (strArr.length < 4) {
            String strValueOf = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        int i10 = 1;
        Matcher matcher = f80878a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String strValueOf2 = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf2) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(strGroup)) {
                String strValueOf3 = String.valueOf(strGroup);
                C15710s.m80717i("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown HEVC profile string: ".concat(strValueOf3) : new String("Unknown HEVC profile string: "));
                return null;
            }
            i10 = 2;
        }
        String str2 = strArr[3];
        Integer numM77084z = m77084z(str2);
        if (numM77084z != null) {
            return new Pair<>(Integer.valueOf(i10), numM77084z);
        }
        String strValueOf4 = String.valueOf(str2);
        C15710s.m80717i("MediaCodecUtil", strValueOf4.length() != 0 ? "Unknown HEVC level string: ".concat(strValueOf4) : new String("Unknown HEVC level string: "));
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static Pair<Integer, Integer> m77083y(String str, String[] strArr) {
        if (strArr.length < 3) {
            String strValueOf = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iM77058N = m77058N(i10);
            if (iM77058N == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown VP9 profile: ");
                sb2.append(i10);
                C15710s.m80717i("MediaCodecUtil", sb2.toString());
                return null;
            }
            int iM77057M = m77057M(i11);
            if (iM77057M != -1) {
                return new Pair<>(Integer.valueOf(iM77058N), Integer.valueOf(iM77057M));
            }
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Unknown VP9 level: ");
            sb3.append(i11);
            C15710s.m80717i("MediaCodecUtil", sb3.toString());
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(str);
            C15710s.m80717i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf2) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: z */
    public static Integer m77084z(String str) {
        if (str == null) {
            return null;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 70821:
                if (str.equals("H30")) {
                    b10 = 0;
                }
                break;
            case 70914:
                if (str.equals("H60")) {
                    b10 = 1;
                }
                break;
            case 70917:
                if (str.equals("H63")) {
                    b10 = 2;
                }
                break;
            case 71007:
                if (str.equals("H90")) {
                    b10 = 3;
                }
                break;
            case 71010:
                if (str.equals("H93")) {
                    b10 = 4;
                }
                break;
            case 74665:
                if (str.equals("L30")) {
                    b10 = 5;
                }
                break;
            case 74758:
                if (str.equals("L60")) {
                    b10 = 6;
                }
                break;
            case 74761:
                if (str.equals("L63")) {
                    b10 = 7;
                }
                break;
            case 74851:
                if (str.equals("L90")) {
                    b10 = 8;
                }
                break;
            case 74854:
                if (str.equals("L93")) {
                    b10 = 9;
                }
                break;
            case 2193639:
                if (str.equals("H120")) {
                    b10 = 10;
                }
                break;
            case 2193642:
                if (str.equals("H123")) {
                    b10 = 11;
                }
                break;
            case 2193732:
                if (str.equals("H150")) {
                    b10 = 12;
                }
                break;
            case 2193735:
                if (str.equals("H153")) {
                    b10 = 13;
                }
                break;
            case 2193738:
                if (str.equals("H156")) {
                    b10 = 14;
                }
                break;
            case 2193825:
                if (str.equals("H180")) {
                    b10 = 15;
                }
                break;
            case 2193828:
                if (str.equals("H183")) {
                    b10 = 16;
                }
                break;
            case 2193831:
                if (str.equals("H186")) {
                    b10 = 17;
                }
                break;
            case 2312803:
                if (str.equals("L120")) {
                    b10 = 18;
                }
                break;
            case 2312806:
                if (str.equals("L123")) {
                    b10 = 19;
                }
                break;
            case 2312896:
                if (str.equals("L150")) {
                    b10 = 20;
                }
                break;
            case 2312899:
                if (str.equals("L153")) {
                    b10 = 21;
                }
                break;
            case 2312902:
                if (str.equals("L156")) {
                    b10 = 22;
                }
                break;
            case 2312989:
                if (str.equals("L180")) {
                    b10 = BTConstants.NOTIFY_TYPE_XMLY;
                }
                break;
            case 2312992:
                if (str.equals("L183")) {
                    b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                }
                break;
            case 2312995:
                if (str.equals("L186")) {
                    b10 = 25;
                }
                break;
        }
        switch (b10) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 32;
            case 3:
                return 128;
            case 4:
                return 512;
            case 5:
                return 1;
            case 6:
                return 4;
            case 7:
                return 16;
            case 8:
                return 64;
            case 9:
                return 256;
            case 10:
                return 2048;
            case 11:
                return 8192;
            case 12:
                return 32768;
            case 13:
                return 131072;
            case 14:
                return 524288;
            case 15:
                return Integer.valueOf(BmLocated.ALIGN_BOTTOM);
            case 16:
                return Integer.valueOf(BmLocated.ALIGN_RIGHT);
            case 17:
                return Integer.valueOf(SystemUtil.FLAG_MUTABLE);
            case 18:
                return 1024;
            case 19:
                return 4096;
            case 20:
                return 16384;
            case 21:
                return 65536;
            case 22:
                return Integer.valueOf(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
            case 23:
                return 1048576;
            case 24:
                return Integer.valueOf(BmLocated.ALIGN_LEFT);
            case 25:
                return Integer.valueOf(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            default:
                return null;
        }
    }
}
