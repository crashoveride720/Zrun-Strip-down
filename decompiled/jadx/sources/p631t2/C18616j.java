package p631t2;

import android.annotation.SuppressLint;
import android.util.Pair;
import androidx.media3.common.C1072a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p055ar.C3091e0;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.component.utils.SystemUtil;
import com.qix.library.sdk.BTConstants;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kg.AbstractC15407z;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import p567q2.C17549a0;
import p567q2.C17564i;

/* JADX INFO: renamed from: t2.j */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class C18616j {

    /* JADX INFO: renamed from: a */
    public static final byte[] f94458a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final String[] f94459b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: c */
    public static final Pattern f94460c = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: A */
    public static Pair<Integer, Integer> m90138A(String str, String[] strArr) {
        if (strArr.length < 3) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iM90144G = m90144G(i10);
            if (iM90144G == -1) {
                C18642w.m90344i("CodecSpecificDataUtil", "Unknown VP9 profile: " + i10);
                return null;
            }
            int iM90143F = m90143F(i11);
            if (iM90143F != -1) {
                return new Pair<>(Integer.valueOf(iM90144G), Integer.valueOf(iM90143F));
            }
            C18642w.m90344i("CodecSpecificDataUtil", "Unknown VP9 level: " + i11);
            return null;
        } catch (NumberFormatException unused) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: B */
    public static Integer m90139B(String str) {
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

    /* JADX INFO: renamed from: C */
    public static int m90140C(int i10) {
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

    /* JADX INFO: renamed from: D */
    public static Pair<Integer, Integer> m90141D(byte[] bArr) {
        C18615i0 c18615i0 = new C18615i0(bArr);
        c18615i0.m90112a0(9);
        int iM90096L = c18615i0.m90096L();
        c18615i0.m90112a0(20);
        return Pair.create(Integer.valueOf(c18615i0.m90100P()), Integer.valueOf(iM90096L));
    }

    /* JADX INFO: renamed from: E */
    public static boolean m90142E(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    /* JADX INFO: renamed from: F */
    public static int m90143F(int i10) {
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

    /* JADX INFO: renamed from: G */
    public static int m90144G(int i10) {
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
    public static int m90145a(int i10, int i11) {
        if (i10 == 0) {
            if (i11 == 0) {
                return BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
            }
            return -1;
        }
        if (i10 == 1) {
            if (i11 == 0) {
                return 513;
            }
            return i11 == 1 ? 514 : -1;
        }
        if (i10 != 2) {
            return -1;
        }
        if (i11 == 1) {
            return 1026;
        }
        return i11 == 2 ? 1028 : -1;
    }

    /* JADX INFO: renamed from: b */
    public static int m90146b(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 != 3) {
            return i10 != 4 ? -1 : 16;
        }
        return 8;
    }

    /* JADX INFO: renamed from: c */
    public static int m90147c(int i10) {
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

    /* JADX INFO: renamed from: d */
    public static int m90148d(int i10) {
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

    /* JADX INFO: renamed from: e */
    public static int m90149e(int i10) {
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

    /* JADX INFO: renamed from: f */
    public static String m90150f(int i10, int i11, int i12) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* JADX INFO: renamed from: g */
    public static List<byte[]> m90151g(boolean z10) {
        return Collections.singletonList(z10 ? new byte[]{1} : new byte[]{0});
    }

    /* JADX INFO: renamed from: h */
    public static String m90152h(int i10, int i11) {
        if (i10 > 9) {
            return C18643w0.m90358E("dvh1.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        return i10 > 8 ? C18643w0.m90358E("dvav.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11)) : C18643w0.m90358E("dvhe.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: i */
    public static String m90153i(int i10, int i11) {
        return C18643w0.m90358E("s263.%d.%d", Integer.valueOf(i10), Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: j */
    public static String m90154j(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
        StringBuilder sb2 = new StringBuilder(C18643w0.m90358E("hvc1.%s%d.%X.%c%d", f94459b[i10], Integer.valueOf(i11), Integer.valueOf(i12), Character.valueOf(z10 ? 'H' : Matrix.MATRIX_TYPE_RANDOM_LT), Integer.valueOf(i13)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i14 = 0; i14 < length; i14++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i14])));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public static String m90155k(byte[] bArr) {
        C18615i0 c18615i0 = new C18615i0(bArr);
        c18615i0.m90115c0();
        c18615i0.m90114b0(4);
        int iM90096L = c18615i0.m90096L();
        int iM90096L2 = c18615i0.m90096L();
        c18615i0.m90114b0(1);
        c18615i0.m90115c0();
        c18615i0.m90115c0();
        String strM90093I = c18615i0.m90093I(4);
        if (strM90093I.equals("mp4a")) {
            c18615i0.m90115c0();
            c18615i0.m90114b0(2);
            C18613h0 c18613h0 = new C18613h0();
            c18613h0.m90070m(c18615i0);
            int iM90065h = c18613h0.m90065h(5);
            if (iM90065h == 31) {
                iM90065h = c18613h0.m90065h(6) + 32;
            }
            strM90093I = strM90093I + ".40." + iM90065h;
        }
        return C18643w0.m90358E("iamf.%03X.%03X.%s", Integer.valueOf(iM90096L), Integer.valueOf(iM90096L2), strM90093I);
    }

    /* JADX INFO: renamed from: l */
    public static byte[] m90156l(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = f94458a;
        byte[] bArr3 = new byte[bArr2.length + i11];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i10, bArr3, bArr2.length, i11);
        return bArr3;
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC15407z<byte[]> m90157m(byte b10, byte b11, byte b12, byte b13) {
        return AbstractC15407z.m79720D(new byte[]{1, 1, b10, 2, 1, b11, 3, 1, b12, 4, 1, b13});
    }

    /* JADX INFO: renamed from: n */
    public static int m90158n(int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                switch (i10) {
                    case 4:
                        return 3;
                    case 8:
                        return 4;
                    case 16:
                        return 5;
                    case 32:
                        return 6;
                    case 64:
                        return 7;
                    case 128:
                        return 8;
                    case 256:
                        return 9;
                    case 512:
                        return 10;
                    case 1024:
                        return 11;
                    case 2048:
                        return 12;
                    case 4096:
                        return 13;
                    default:
                        C3091e0.m13616a("Unknown Dolby Vision level: ", i10);
                        return 0;
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: o */
    public static int m90159o(int i10) {
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 32) {
            return 5;
        }
        if (i10 == 64) {
            return 6;
        }
        if (i10 == 128) {
            return 7;
        }
        if (i10 == 256) {
            return 8;
        }
        if (i10 == 512) {
            return 9;
        }
        if (i10 == 1024) {
            return 10;
        }
        C3091e0.m13616a("Unknown Dolby Vision profile: ", i10);
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public static Integer m90160p(String str) {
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

    /* JADX INFO: renamed from: q */
    public static Integer m90161q(String str) {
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
            case "10":
                return 1024;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static Pair<Integer, Integer> m90162r(String str, String[] strArr) {
        int iM90140C;
        if (strArr.length != 3) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(C17549a0.m85618g(Integer.parseInt(strArr[1], 16))) && (iM90140C = m90140C(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iM90140C), 0);
            }
        } catch (NumberFormatException unused) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static Pair<Integer, Integer> m90163s(String str, String[] strArr) {
        if (strArr.length != 4) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int i12 = Integer.parseInt(strArr[3]);
            int iM90145a = m90145a(i10, i11);
            if (iM90145a == -1) {
                C18642w.m90344i("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i10 + "." + i11);
                return null;
            }
            int iM90146b = m90146b(i12);
            if (iM90146b != -1) {
                return new Pair<>(Integer.valueOf(iM90145a), Integer.valueOf(iM90146b));
            }
            C18642w.m90344i("CodecSpecificDataUtil", "Unknown AC-4 level: " + i12);
            return null;
        } catch (NumberFormatException unused) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static Pair<Integer, Integer> m90164t(String str, String[] strArr, C17564i c17564i) {
        int i10;
        if (strArr.length < 4) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i11 = 1;
        try {
            int i12 = Integer.parseInt(strArr[1]);
            int i13 = Integer.parseInt(strArr[2].substring(0, 2));
            int i14 = Integer.parseInt(strArr[3]);
            if (i12 != 0) {
                C18642w.m90344i("CodecSpecificDataUtil", "Unknown AV1 profile: " + i12);
                return null;
            }
            if (i14 != 8 && i14 != 10) {
                C18642w.m90344i("CodecSpecificDataUtil", "Unknown AV1 bit depth: " + i14);
                return null;
            }
            if (i14 != 8) {
                i11 = (c17564i == null || !(c17564i.f89490d != null || (i10 = c17564i.f89489c) == 7 || i10 == 6)) ? 2 : 4096;
            }
            int iM90147c = m90147c(i13);
            if (iM90147c != -1) {
                return new Pair<>(Integer.valueOf(i11), Integer.valueOf(iM90147c));
            }
            C18642w.m90344i("CodecSpecificDataUtil", "Unknown AV1 level: " + i13);
            return null;
        } catch (NumberFormatException unused) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public static Pair<Integer, Integer> m90165u(String str, String[] strArr) {
        int i10;
        int i11;
        if (strArr.length < 2) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i10 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i12 = Integer.parseInt(strArr[1]);
                i10 = Integer.parseInt(strArr[2]);
                i11 = i12;
            }
            int iM90149e = m90149e(i11);
            if (iM90149e == -1) {
                C18642w.m90344i("CodecSpecificDataUtil", "Unknown AVC profile: " + i11);
                return null;
            }
            int iM90148d = m90148d(i10);
            if (iM90148d != -1) {
                return new Pair<>(Integer.valueOf(iM90149e), Integer.valueOf(iM90148d));
            }
            C18642w.m90344i("CodecSpecificDataUtil", "Unknown AVC level: " + i10);
            return null;
        } catch (NumberFormatException unused) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public static Pair<Integer, Integer> m90166v(C1072a c1072a) {
        String str = c1072a.f4700k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(c1072a.f4704o)) {
            return m90167w(c1072a.f4700k, strArrSplit);
        }
        byte b10 = 0;
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 2986313:
                if (!str2.equals("ac-4")) {
                    b10 = -1;
                }
                break;
            case 3004662:
                b10 = !str2.equals("av01") ? (byte) -1 : (byte) 1;
                break;
            case 3006243:
                b10 = !str2.equals("avc1") ? (byte) -1 : (byte) 2;
                break;
            case 3006244:
                b10 = !str2.equals("avc2") ? (byte) -1 : (byte) 3;
                break;
            case 3199032:
                b10 = !str2.equals("hev1") ? (byte) -1 : (byte) 4;
                break;
            case 3214780:
                b10 = !str2.equals("hvc1") ? (byte) -1 : (byte) 5;
                break;
            case 3224753:
                b10 = !str2.equals("iamf") ? (byte) -1 : (byte) 6;
                break;
            case 3356560:
                b10 = !str2.equals("mp4a") ? (byte) -1 : (byte) 7;
                break;
            case 3475740:
                b10 = !str2.equals("s263") ? (byte) -1 : (byte) 8;
                break;
            case 3624515:
                b10 = !str2.equals("vp09") ? (byte) -1 : (byte) 9;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return m90163s(c1072a.f4700k, strArrSplit);
            case 1:
                return m90164t(c1072a.f4700k, strArrSplit, c1072a.f4677E);
            case 2:
            case 3:
                return m90165u(c1072a.f4700k, strArrSplit);
            case 4:
            case 5:
                return m90169y(c1072a.f4700k, strArrSplit, c1072a.f4677E);
            case 6:
                return m90170z(c1072a.f4700k, strArrSplit);
            case 7:
                return m90162r(c1072a.f4700k, strArrSplit);
            case 8:
                return m90168x(c1072a.f4700k, strArrSplit);
            case 9:
                return m90138A(c1072a.f4700k, strArrSplit);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static Pair<Integer, Integer> m90167w(String str, String[] strArr) {
        if (strArr.length < 3) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f94460c.matcher(strArr[1]);
        if (!matcher.matches()) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM90161q = m90161q(strGroup);
        if (numM90161q == null) {
            C18642w.m90344i("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM90160p = m90160p(str2);
        if (numM90160p != null) {
            return new Pair<>(numM90161q, numM90160p);
        }
        C18642w.m90344i("CodecSpecificDataUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static Pair<Integer, Integer> m90168x(String str, String[] strArr) {
        Pair<Integer, Integer> pair = new Pair<>(1, 1);
        if (strArr.length < 3) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
        try {
            return new Pair<>(Integer.valueOf(Integer.parseInt(strArr[1])), Integer.valueOf(Integer.parseInt(strArr[2])));
        } catch (NumberFormatException unused) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
    }

    /* JADX INFO: renamed from: y */
    public static Pair<Integer, Integer> m90169y(String str, String[] strArr, C17564i c17564i) {
        if (strArr.length < 4) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i10 = 1;
        Matcher matcher = f94460c.matcher(strArr[1]);
        if (!matcher.matches()) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            i10 = 6;
            if (SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(strGroup)) {
                i10 = (c17564i == null || c17564i.f89489c != 6) ? 2 : 4096;
            } else if (!"6".equals(strGroup)) {
                C18642w.m90344i("CodecSpecificDataUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
        }
        String str2 = strArr[3];
        Integer numM90139B = m90139B(str2);
        if (numM90139B != null) {
            return new Pair<>(Integer.valueOf(i10), numM90139B);
        }
        C18642w.m90344i("CodecSpecificDataUtil", "Unknown HEVC level string: " + str2);
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static Pair<Integer, Integer> m90170z(String str, String[] strArr) {
        int i10 = 4;
        if (strArr.length < 4) {
            C18642w.m90344i("CodecSpecificDataUtil", "Ignoring malformed IAMF codec string: " + str);
            return null;
        }
        try {
            int i11 = 1 << (Integer.parseInt(strArr[1]) + 16);
            String str2 = strArr[3];
            str2.getClass();
            switch (str2) {
                case "Opus":
                    i10 = 1;
                    break;
                case "fLaC":
                    break;
                case "ipcm":
                    i10 = 8;
                    break;
                case "mp4a":
                    i10 = 2;
                    break;
                default:
                    C18642w.m90344i("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArr[3]);
                    return null;
            }
            return new Pair<>(Integer.valueOf(16777216 | i11 | i10), 0);
        } catch (NumberFormatException e10) {
            C18642w.m90345j("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArr[1], e10);
            return null;
        }
    }
}
