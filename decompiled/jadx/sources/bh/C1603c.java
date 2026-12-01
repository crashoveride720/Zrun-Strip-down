package bh;

import androidx.recyclerview.widget.C1167l;
import com.baidu.p055ar.auth.FeatureCodes;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.jieli.jl_rcsp.constant.Command;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import p580qg.C17673h;
import p614rp.C18248r0;
import p732xg.C20166c;
import p732xg.C20168e;

/* JADX INFO: renamed from: bh.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C1603c {

    /* JADX INFO: renamed from: b */
    public static final char[] f7278b;

    /* JADX INFO: renamed from: d */
    public static final char[] f7280d;

    /* JADX INFO: renamed from: a */
    public static final char[] f7277a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'M', 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', 'Y', Matrix.MATRIX_TYPE_ZERO};

    /* JADX INFO: renamed from: c */
    public static final char[] f7279c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* JADX INFO: renamed from: e */
    public static final char[] f7281e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'M', 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', 'Y', Matrix.MATRIX_TYPE_ZERO, '{', '|', '}', '~', 127};

    /* JADX INFO: renamed from: bh.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7282a;

        static {
            int[] iArr = new int[b.values().length];
            f7282a = iArr;
            try {
                iArr[b.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7282a[b.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7282a[b.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7282a[b.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7282a[b.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: bh.c$b */
    public enum b {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE
    }

    static {
        char[] cArr = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
        f7278b = cArr;
        f7280d = cArr;
    }

    /* JADX INFO: renamed from: a */
    public static C20168e m8305a(byte[] bArr) throws C17673h {
        C20166c c20166c = new C20166c(bArr);
        StringBuilder sb2 = new StringBuilder(100);
        StringBuilder sb3 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        b bVarM8307c = b.ASCII_ENCODE;
        do {
            b bVar = b.ASCII_ENCODE;
            if (bVarM8307c == bVar) {
                bVarM8307c = m8307c(c20166c, sb2, sb3);
            } else {
                int i10 = a.f7282a[bVarM8307c.ordinal()];
                if (i10 == 1) {
                    m8309e(c20166c, sb2);
                } else if (i10 == 2) {
                    m8311g(c20166c, sb2);
                } else if (i10 == 3) {
                    m8306b(c20166c, sb2);
                } else if (i10 == 4) {
                    m8310f(c20166c, sb2);
                } else {
                    if (i10 != 5) {
                        throw C17673h.m86239a();
                    }
                    m8308d(c20166c, sb2, arrayList);
                }
                bVarM8307c = bVar;
            }
            if (bVarM8307c == b.PAD_ENCODE) {
                break;
            }
        } while (c20166c.m95429a() > 0);
        if (sb3.length() > 0) {
            sb2.append((CharSequence) sb3);
        }
        String string = sb2.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new C20168e(bArr, string, arrayList, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m8306b(C20166c c20166c, StringBuilder sb2) throws C17673h {
        int iM95432d;
        int[] iArr = new int[3];
        while (c20166c.m95429a() != 8 && (iM95432d = c20166c.m95432d(8)) != 254) {
            m8312h(iM95432d, c20166c.m95432d(8), iArr);
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (i11 == 0) {
                    sb2.append('\r');
                } else if (i11 == 1) {
                    sb2.append('*');
                } else if (i11 == 2) {
                    sb2.append('>');
                } else if (i11 == 3) {
                    sb2.append(' ');
                } else if (i11 < 14) {
                    sb2.append((char) (i11 + 44));
                } else {
                    if (i11 >= 40) {
                        throw C17673h.m86239a();
                    }
                    sb2.append((char) (i11 + 51));
                }
            }
            if (c20166c.m95429a() <= 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m8307c(C20166c c20166c, StringBuilder sb2, StringBuilder sb3) throws C17673h {
        boolean z10 = false;
        do {
            int iM95432d = c20166c.m95432d(8);
            if (iM95432d == 0) {
                throw C17673h.m86239a();
            }
            if (iM95432d > 128) {
                if (iM95432d != 129) {
                    if (iM95432d > 229) {
                        switch (iM95432d) {
                            case 230:
                                return b.C40_ENCODE;
                            case 231:
                                return b.BASE256_ENCODE;
                            case 232:
                                sb2.append((char) 29);
                                break;
                            case 233:
                            case 234:
                            case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                                break;
                            case 235:
                                z10 = true;
                                break;
                            case 236:
                                sb2.append("[)>\u001e05\u001d");
                                sb3.insert(0, "\u001e\u0004");
                                break;
                            case 237:
                                sb2.append("[)>\u001e06\u001d");
                                sb3.insert(0, "\u001e\u0004");
                                break;
                            case 238:
                                return b.ANSIX12_ENCODE;
                            case 239:
                                return b.TEXT_ENCODE;
                            case 240:
                                return b.EDIFACT_ENCODE;
                            default:
                                if (iM95432d != 254 || c20166c.m95429a() != 0) {
                                    throw C17673h.m86239a();
                                }
                                break;
                        }
                    } else {
                        int i10 = iM95432d + ErrorCode.ERR_OPEN_FILE;
                        if (i10 < 10) {
                            sb2.append('0');
                        }
                        sb2.append(i10);
                    }
                } else {
                    return b.PAD_ENCODE;
                }
            } else {
                if (z10) {
                    iM95432d += 128;
                }
                sb2.append((char) (iM95432d - 1));
                return b.ASCII_ENCODE;
            }
        } while (c20166c.m95429a() > 0);
        return b.ASCII_ENCODE;
    }

    /* JADX INFO: renamed from: d */
    public static void m8308d(C20166c c20166c, StringBuilder sb2, Collection<byte[]> collection) throws C17673h {
        int iM95431c = c20166c.m95431c();
        int i10 = iM95431c + 2;
        int iM8313i = m8313i(c20166c.m95432d(8), iM95431c + 1);
        if (iM8313i == 0) {
            iM8313i = c20166c.m95429a() / 8;
        } else if (iM8313i >= 250) {
            iM8313i = ((iM8313i - 249) * C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION) + m8313i(c20166c.m95432d(8), i10);
            i10 = iM95431c + 3;
        }
        if (iM8313i < 0) {
            throw C17673h.m86239a();
        }
        byte[] bArr = new byte[iM8313i];
        int i11 = 0;
        while (i11 < iM8313i) {
            if (c20166c.m95429a() < 8) {
                throw C17673h.m86239a();
            }
            bArr[i11] = (byte) m8313i(c20166c.m95432d(8), i10);
            i11++;
            i10++;
        }
        collection.add(bArr);
        try {
            sb2.append(new String(bArr, "ISO8859_1"));
        } catch (UnsupportedEncodingException e10) {
            C18248r0.m88772a("Platform does not support required encoding: ".concat(String.valueOf(e10)));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8309e(C20166c c20166c, StringBuilder sb2) throws C17673h {
        int iM95432d;
        int[] iArr = new int[3];
        boolean z10 = false;
        int i10 = 0;
        while (c20166c.m95429a() != 8 && (iM95432d = c20166c.m95432d(8)) != 254) {
            m8312h(iM95432d, c20166c.m95432d(8), iArr);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            char[] cArr = f7278b;
                            if (i12 < cArr.length) {
                                char c10 = cArr[i12];
                                if (z10) {
                                    sb2.append((char) (c10 + 128));
                                    z10 = false;
                                } else {
                                    sb2.append(c10);
                                }
                            } else if (i12 == 27) {
                                sb2.append((char) 29);
                            } else {
                                if (i12 != 30) {
                                    throw C17673h.m86239a();
                                }
                                z10 = true;
                            }
                        } else {
                            if (i10 != 3) {
                                throw C17673h.m86239a();
                            }
                            if (z10) {
                                sb2.append((char) (i12 + 224));
                                z10 = false;
                            } else {
                                sb2.append((char) (i12 + 96));
                            }
                        }
                    } else if (z10) {
                        sb2.append((char) (i12 + 128));
                        z10 = false;
                    } else {
                        sb2.append((char) i12);
                    }
                    i10 = 0;
                } else if (i12 < 3) {
                    i10 = i12 + 1;
                } else {
                    char[] cArr2 = f7277a;
                    if (i12 >= cArr2.length) {
                        throw C17673h.m86239a();
                    }
                    char c11 = cArr2[i12];
                    if (z10) {
                        sb2.append((char) (c11 + 128));
                        z10 = false;
                    } else {
                        sb2.append(c11);
                    }
                }
            }
            if (c20166c.m95429a() <= 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m8310f(C20166c c20166c, StringBuilder sb2) {
        while (c20166c.m95429a() > 16) {
            for (int i10 = 0; i10 < 4; i10++) {
                int iM95432d = c20166c.m95432d(6);
                if (iM95432d == 31) {
                    int iM95430b = 8 - c20166c.m95430b();
                    if (iM95430b != 8) {
                        c20166c.m95432d(iM95430b);
                        return;
                    }
                    return;
                }
                if ((iM95432d & 32) == 0) {
                    iM95432d |= 64;
                }
                sb2.append((char) iM95432d);
            }
            if (c20166c.m95429a() <= 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m8311g(C20166c c20166c, StringBuilder sb2) throws C17673h {
        int iM95432d;
        int[] iArr = new int[3];
        boolean z10 = false;
        int i10 = 0;
        while (c20166c.m95429a() != 8 && (iM95432d = c20166c.m95432d(8)) != 254) {
            m8312h(iM95432d, c20166c.m95432d(8), iArr);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            char[] cArr = f7280d;
                            if (i12 < cArr.length) {
                                char c10 = cArr[i12];
                                if (z10) {
                                    sb2.append((char) (c10 + 128));
                                    z10 = false;
                                } else {
                                    sb2.append(c10);
                                }
                            } else if (i12 == 27) {
                                sb2.append((char) 29);
                            } else {
                                if (i12 != 30) {
                                    throw C17673h.m86239a();
                                }
                                z10 = true;
                            }
                        } else {
                            if (i10 != 3) {
                                throw C17673h.m86239a();
                            }
                            char[] cArr2 = f7281e;
                            if (i12 >= cArr2.length) {
                                throw C17673h.m86239a();
                            }
                            char c11 = cArr2[i12];
                            if (z10) {
                                sb2.append((char) (c11 + 128));
                                z10 = false;
                            } else {
                                sb2.append(c11);
                            }
                        }
                    } else if (z10) {
                        sb2.append((char) (i12 + 128));
                        z10 = false;
                    } else {
                        sb2.append((char) i12);
                    }
                    i10 = 0;
                } else if (i12 < 3) {
                    i10 = i12 + 1;
                } else {
                    char[] cArr3 = f7279c;
                    if (i12 >= cArr3.length) {
                        throw C17673h.m86239a();
                    }
                    char c12 = cArr3[i12];
                    if (z10) {
                        sb2.append((char) (c12 + 128));
                        z10 = false;
                    } else {
                        sb2.append(c12);
                    }
                }
            }
            if (c20166c.m95429a() <= 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m8312h(int i10, int i11, int[] iArr) {
        int i12 = ((i10 << 8) + i11) - 1;
        int i13 = i12 / FeatureCodes.ADVANCE_BEAUTY;
        iArr[0] = i13;
        int i14 = i12 - (i13 * FeatureCodes.ADVANCE_BEAUTY);
        int i15 = i14 / 40;
        iArr[1] = i15;
        iArr[2] = i14 - (i15 * 40);
    }

    /* JADX INFO: renamed from: i */
    public static int m8313i(int i10, int i11) {
        int i12 = i10 - (((i11 * 149) % 255) + 1);
        return i12 >= 0 ? i12 : i12 + 256;
    }
}
