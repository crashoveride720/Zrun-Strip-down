package p286dh;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import p580qg.C17671f;

/* JADX INFO: renamed from: dh.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C13088j {
    /* JADX INFO: renamed from: a */
    public static int m70408a(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        if (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            while (m70413f(cCharAt) && i10 < length) {
                i11++;
                i10++;
                if (i10 < length) {
                    cCharAt = charSequence.charAt(i10);
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static String m70409b(String str, EnumC13090l enumC13090l, C17671f c17671f, C17671f c17671f2) {
        int iM70391e = 0;
        InterfaceC13085g[] interfaceC13085gArr = {new C13079a(), new C13081c(), new C13091m(), new C13092n(), new C13084f(), new C13080b()};
        C13086h c13086h = new C13086h(str);
        c13086h.m70400n(enumC13090l);
        c13086h.m70398l(c17671f, c17671f2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            c13086h.m70404r((char) 236);
            c13086h.m70399m(2);
            c13086h.f73743f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            c13086h.m70404r((char) 237);
            c13086h.m70399m(2);
            c13086h.f73743f += 7;
        }
        while (c13086h.m70395i()) {
            interfaceC13085gArr[iM70391e].mo70361a(c13086h);
            if (c13086h.m70391e() >= 0) {
                iM70391e = c13086h.m70391e();
                c13086h.m70396j();
            }
        }
        int iM70387a = c13086h.m70387a();
        c13086h.m70402p();
        int iM70424a = c13086h.m70393g().m70424a();
        if (iM70387a < iM70424a && iM70391e != 0 && iM70391e != 5 && iM70391e != 4) {
            c13086h.m70404r((char) 254);
        }
        StringBuilder sbM70388b = c13086h.m70388b();
        if (sbM70388b.length() < iM70424a) {
            sbM70388b.append((char) 129);
        }
        while (sbM70388b.length() < iM70424a) {
            sbM70388b.append(m70422o(sbM70388b.length() + 1));
        }
        return c13086h.m70388b().toString();
    }

    /* JADX INFO: renamed from: c */
    public static int m70410c(float[] fArr, int[] iArr, int i10, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i11 = 0; i11 < 6; i11++) {
            int iCeil = (int) Math.ceil(fArr[i11]);
            iArr[i11] = iCeil;
            if (i10 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i10 = iCeil;
            }
            if (i10 == iCeil) {
                bArr[i11] = (byte) (bArr[i11] + 1);
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static int m70411d(byte[] bArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 += bArr[i11];
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public static void m70412e(char c10) {
        String hexString = Integer.toHexString(c10);
        throw new IllegalArgumentException("Illegal character: " + c10 + " (0x" + "0000".substring(0, 4 - hexString.length()).concat(hexString) + ')');
    }

    /* JADX INFO: renamed from: f */
    public static boolean m70413f(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    /* JADX INFO: renamed from: g */
    public static boolean m70414g(char c10) {
        return c10 >= 128 && c10 <= 255;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m70415h(char c10) {
        if (c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m70416i(char c10) {
        return c10 >= ' ' && c10 <= '^';
    }

    /* JADX INFO: renamed from: j */
    public static boolean m70417j(char c10) {
        if (c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'a' && c10 <= 'z';
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m70418k(char c10) {
        if (m70420m(c10) || c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m70419l(char c10) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m70420m(char c10) {
        return c10 == '\r' || c10 == '*' || c10 == '>';
    }

    /* JADX INFO: renamed from: n */
    public static int m70421n(CharSequence charSequence, int i10, int i11) {
        float[] fArr;
        float f10;
        if (i10 >= charSequence.length()) {
            return i11;
        }
        float f11 = 2.0f;
        float f12 = 1.0f;
        int i12 = 5;
        if (i11 == 0) {
            fArr = new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i11] = 0.0f;
        }
        int i13 = 0;
        while (true) {
            int i14 = i10 + i13;
            if (i14 == charSequence.length()) {
                byte[] bArr = new byte[6];
                int[] iArr = new int[6];
                int iM70410c = m70410c(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iM70411d = m70411d(bArr);
                if (iArr[0] == iM70410c) {
                    return 0;
                }
                if (iM70411d == 1 && bArr[i12] > 0) {
                    return i12;
                }
                if (iM70411d == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (iM70411d != 1 || bArr[2] <= 0) {
                    return (iM70411d != 1 || bArr[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char cCharAt = charSequence.charAt(i14);
            i13++;
            if (m70413f(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
                f10 = f12;
            } else if (m70414g(cCharAt)) {
                f10 = f12;
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f11;
            } else {
                f10 = f12;
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + f10;
            }
            if (m70415h(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m70414g(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m70417j(cCharAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (m70414g(cCharAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (m70418k(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (m70414g(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (m70416i(cCharAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (m70414g(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (m70419l(cCharAt)) {
                fArr[i12] = fArr[i12] + 4.0f;
            } else {
                fArr[i12] = fArr[i12] + f10;
            }
            if (i13 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                m70410c(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int iM70411d2 = m70411d(bArr2);
                int i15 = iArr2[0];
                int i16 = iArr2[i12];
                if (i15 < i16 && i15 < iArr2[1] && i15 < iArr2[2] && i15 < iArr2[3] && i15 < iArr2[4]) {
                    return 0;
                }
                if (i16 >= i15) {
                    byte b10 = bArr2[1];
                    byte b11 = bArr2[2];
                    byte b12 = bArr2[3];
                    byte b13 = bArr2[4];
                    if (b10 + b11 + b12 + b13 != 0) {
                        if (iM70411d2 == 1 && b13 > 0) {
                            return 4;
                        }
                        if (iM70411d2 == 1 && b11 > 0) {
                            return 2;
                        }
                        if (iM70411d2 == 1 && b12 > 0) {
                            return 3;
                        }
                        int i17 = iArr2[1];
                        if (i17 + 1 < i15 && i17 + 1 < i16 && i17 + 1 < iArr2[4] && i17 + 1 < iArr2[2]) {
                            int i18 = iArr2[3];
                            if (i17 < i18) {
                                return 1;
                            }
                            if (i17 == i18) {
                                for (int i19 = i10 + i13 + 1; i19 < charSequence.length(); i19++) {
                                    char cCharAt2 = charSequence.charAt(i19);
                                    if (m70420m(cCharAt2)) {
                                        return 3;
                                    }
                                    if (!m70418k(cCharAt2)) {
                                        break;
                                    }
                                }
                                return 1;
                            }
                        }
                    }
                }
                return i12;
            }
            f12 = f10;
            i12 = i12;
            f11 = 2.0f;
        }
    }

    /* JADX INFO: renamed from: o */
    public static char m70422o(int i10) {
        int i11 = (i10 * 149) % 253;
        int i12 = i11 + 130;
        if (i12 > 254) {
            i12 = i11 - 124;
        }
        return (char) i12;
    }
}
