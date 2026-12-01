package sg;

import com.artillery.wechat.model.ResultKt;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.util.Arrays;
import p580qg.C17673h;
import p606rg.C18138a;
import p614rp.C18248r0;
import p732xg.C20165b;
import p732xg.C20168e;
import p784zg.C21248a;
import p784zg.C21250c;
import p784zg.C21252e;

/* JADX INFO: renamed from: sg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C18489a {

    /* JADX INFO: renamed from: b */
    public static final String[] f94179b = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", DeviceId.CUIDInfo.I_FIXED, "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: c */
    public static final String[] f94180c = {"CTRL_PS", " ", C11807bt.f67018aB, "b", C11807bt.f67028aL, "d", "e", "f", "g", C11807bt.f67029aM, C11807bt.f67025aI, "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", C11807bt.f67031aO, C11807bt.f67030aN, C11807bt.f67027aK, "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: d */
    public static final String[] f94181d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", JNISearchConst.LAYER_ID_DIVIDER, "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* JADX INFO: renamed from: e */
    public static final String[] f94182e = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", SystemInfoUtil.COMMA, "-", ".", WatchConstant.FAT_FS_ROOT, SystemInfoUtil.COLON, ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* JADX INFO: renamed from: f */
    public static final String[] f94183f = {"CTRL_PS", " ", "0", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "3", "4", "5", "6", "7", ResultKt.QUERY_DEVICE_TYPE, "9", SystemInfoUtil.COMMA, ".", "CTRL_UL", "CTRL_US"};

    /* JADX INFO: renamed from: a */
    public C18138a f94184a;

    /* JADX INFO: renamed from: sg.a$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f94185a;

        static {
            int[] iArr = new int[b.values().length];
            f94185a = iArr;
            try {
                iArr[b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f94185a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f94185a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f94185a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f94185a[b.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: sg.a$b */
    public enum b {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m89680a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = m89684h(zArr, i10 << 3);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public static String m89681e(b bVar, int i10) {
        int i11 = a.f94185a[bVar.ordinal()];
        if (i11 == 1) {
            return f94179b[i10];
        }
        if (i11 == 2) {
            return f94180c[i10];
        }
        if (i11 == 3) {
            return f94181d[i10];
        }
        if (i11 == 4) {
            return f94182e[i10];
        }
        if (i11 == 5) {
            return f94183f[i10];
        }
        C18248r0.m88772a("Bad table");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static String m89682f(boolean[] zArr) {
        int length = zArr.length;
        b bVar = b.UPPER;
        StringBuilder sb2 = new StringBuilder(20);
        b bVarM89683g = bVar;
        int i10 = 0;
        while (i10 < length) {
            if (bVar != b.BINARY) {
                int i11 = bVar == b.DIGIT ? 4 : 5;
                if (length - i10 < i11) {
                    break;
                }
                int iM89685i = m89685i(zArr, i10, i11);
                i10 += i11;
                String strM89681e = m89681e(bVar, iM89685i);
                if (strM89681e.startsWith("CTRL_")) {
                    bVarM89683g = m89683g(strM89681e.charAt(5));
                    if (strM89681e.charAt(6) != 'L') {
                        bVarM89683g = bVar;
                        bVar = bVarM89683g;
                    }
                } else {
                    sb2.append(strM89681e);
                }
                bVar = bVarM89683g;
            } else {
                if (length - i10 < 5) {
                    break;
                }
                int iM89685i2 = m89685i(zArr, i10, 5);
                int i12 = i10 + 5;
                if (iM89685i2 == 0) {
                    if (length - i12 < 11) {
                        break;
                    }
                    iM89685i2 = m89685i(zArr, i12, 11) + 31;
                    i12 = i10 + 16;
                }
                int i13 = 0;
                while (true) {
                    if (i13 >= iM89685i2) {
                        i10 = i12;
                        break;
                    }
                    if (length - i12 < 8) {
                        i10 = length;
                        break;
                    }
                    sb2.append((char) m89685i(zArr, i12, 8));
                    i12 += 8;
                    i13++;
                }
                bVar = bVarM89683g;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    public static b m89683g(char c10) {
        if (c10 == 'B') {
            return b.BINARY;
        }
        if (c10 == 'D') {
            return b.DIGIT;
        }
        if (c10 == 'P') {
            return b.PUNCT;
        }
        if (c10 != 'L') {
            return c10 != 'M' ? b.UPPER : b.MIXED;
        }
        return b.LOWER;
    }

    /* JADX INFO: renamed from: h */
    public static byte m89684h(boolean[] zArr, int i10) {
        int length = zArr.length - i10;
        return (byte) (length >= 8 ? m89685i(zArr, i10, 8) : m89685i(zArr, i10, length) << (8 - length));
    }

    /* JADX INFO: renamed from: i */
    public static int m89685i(boolean[] zArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = i10; i13 < i10 + i11; i13++) {
            i12 <<= 1;
            if (zArr[i13]) {
                i12 |= 1;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: j */
    public static int m89686j(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 << 4)) * i10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean[] m89687b(boolean[] zArr) throws C17673h {
        int i10;
        C21248a c21248a;
        if (this.f94184a.m88415d() <= 2) {
            c21248a = C21248a.f102988j;
            i10 = 6;
        } else {
            i10 = 8;
            if (this.f94184a.m88415d() <= 8) {
                c21248a = C21248a.f102992n;
            } else if (this.f94184a.m88415d() <= 22) {
                c21248a = C21248a.f102987i;
                i10 = 10;
            } else {
                c21248a = C21248a.f102986h;
                i10 = 12;
            }
        }
        int iM88414c = this.f94184a.m88414c();
        int length = zArr.length / i10;
        if (length < iM88414c) {
            throw C17673h.m86239a();
        }
        int length2 = zArr.length % i10;
        int[] iArr = new int[length];
        int i11 = 0;
        while (i11 < length) {
            iArr[i11] = m89685i(zArr, length2, i10);
            i11++;
            length2 += i10;
        }
        try {
            new C21250c(c21248a).m99087a(iArr, length - iM88414c);
            int i12 = 1 << i10;
            int i13 = i12 - 1;
            int i14 = 0;
            for (int i15 = 0; i15 < iM88414c; i15++) {
                int i16 = iArr[i15];
                if (i16 == 0 || i16 == i13) {
                    throw C17673h.m86239a();
                }
                if (i16 == 1 || i16 == i12 - 2) {
                    i14++;
                }
            }
            boolean[] zArr2 = new boolean[(iM88414c * i10) - i14];
            int i17 = 0;
            for (int i18 = 0; i18 < iM88414c; i18++) {
                int i19 = iArr[i18];
                if (i19 == 1 || i19 == i12 - 2) {
                    Arrays.fill(zArr2, i17, (i17 + i10) - 1, i19 > 1);
                    i17 += i10 - 1;
                } else {
                    int i20 = i10 - 1;
                    while (i20 >= 0) {
                        int i21 = i17 + 1;
                        zArr2[i17] = ((1 << i20) & i19) != 0;
                        i20--;
                        i17 = i21;
                    }
                }
            }
            return zArr2;
        } catch (C21252e e10) {
            throw C17673h.m86240b(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public C20168e m89688c(C18138a c18138a) throws C17673h {
        this.f94184a = c18138a;
        boolean[] zArrM89687b = m89687b(m89689d(c18138a.m95451a()));
        C20168e c20168e = new C20168e(m89680a(zArrM89687b), m89682f(zArrM89687b), null, null);
        c20168e.m95447l(zArrM89687b.length);
        return c20168e;
    }

    /* JADX INFO: renamed from: d */
    public final boolean[] m89689d(C20165b c20165b) {
        boolean zM88416e = this.f94184a.m88416e();
        int iM88415d = this.f94184a.m88415d();
        int i10 = (zM88416e ? 11 : 14) + (iM88415d << 2);
        int[] iArr = new int[i10];
        boolean[] zArr = new boolean[m89686j(iM88415d, zM88416e)];
        int i11 = 2;
        if (zM88416e) {
            for (int i12 = 0; i12 < i10; i12++) {
                iArr[i12] = i12;
            }
        } else {
            int i13 = i10 / 2;
            int i14 = ((i10 + 1) + (((i13 - 1) / 15) * 2)) / 2;
            for (int i15 = 0; i15 < i13; i15++) {
                int i16 = (i15 / 15) + i15;
                iArr[(i13 - i15) - 1] = (i14 - i16) - 1;
                iArr[i13 + i15] = i16 + i14 + 1;
            }
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < iM88415d) {
            int i19 = ((iM88415d - i17) << i11) + (zM88416e ? 9 : 12);
            int i20 = i17 << 1;
            int i21 = (i10 - 1) - i20;
            int i22 = 0;
            while (i22 < i19) {
                int i23 = i22 << 1;
                int i24 = 0;
                while (i24 < i11) {
                    int i25 = i20 + i24;
                    int i26 = i20 + i22;
                    zArr[i18 + i23 + i24] = c20165b.m95417f(iArr[i25], iArr[i26]);
                    int i27 = i21 - i24;
                    zArr[(i19 * 2) + i18 + i23 + i24] = c20165b.m95417f(iArr[i26], iArr[i27]);
                    int i28 = iArr[i27];
                    int i29 = i21 - i22;
                    zArr[(i19 * 4) + i18 + i23 + i24] = c20165b.m95417f(i28, iArr[i29]);
                    zArr[(i19 * 6) + i18 + i23 + i24] = c20165b.m95417f(iArr[i29], iArr[i25]);
                    i24++;
                    i11 = 2;
                }
                i22++;
                i11 = 2;
            }
            i18 += i19 << 3;
            i17++;
            i11 = 2;
        }
        return zArr;
    }
}
