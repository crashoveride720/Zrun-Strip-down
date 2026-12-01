package gh;

import java.util.Arrays;
import java.util.Map;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C13963a extends AbstractC13982r {

    /* JADX INFO: renamed from: d */
    public static final char[] f77392d = "0123456789-$:/.+ABCD".toCharArray();

    /* JADX INFO: renamed from: e */
    public static final int[] f77393e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* JADX INFO: renamed from: f */
    public static final char[] f77394f = {'A', 'B', 'C', 'D'};

    /* JADX INFO: renamed from: a */
    public final StringBuilder f77395a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    public int[] f77396b = new int[80];

    /* JADX INFO: renamed from: c */
    public int f77397c = 0;

    /* JADX INFO: renamed from: h */
    public static boolean m73791h(char[] cArr, char c10) {
        if (cArr != null) {
            for (char c11 : cArr) {
                if (c11 == c10) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m {
        int i11;
        StringBuilder sb2;
        Arrays.fill(this.f77396b, 0);
        m73795k(c20164a);
        int iM73794j = m73794j();
        this.f77395a.setLength(0);
        int i12 = iM73794j;
        while (true) {
            int iM73796l = m73796l(i12);
            if (iM73796l == -1) {
                throw C17678m.m86252a();
            }
            this.f77395a.append((char) iM73796l);
            i11 = i12 + 8;
            if ((this.f77395a.length() > 1 && m73791h(f77394f, f77392d[iM73796l])) || i11 >= this.f77397c) {
                break;
            }
            i12 = i11;
        }
        int i13 = i12 + 7;
        int i14 = this.f77396b[i13];
        int i15 = 0;
        for (int i16 = -8; i16 < -1; i16++) {
            i15 += this.f77396b[i11 + i16];
        }
        if (i11 < this.f77397c && i14 < i15 / 2) {
            throw C17678m.m86252a();
        }
        m73797m(iM73794j);
        int i17 = 0;
        while (true) {
            int length = this.f77395a.length();
            sb2 = this.f77395a;
            if (i17 >= length) {
                break;
            }
            sb2.setCharAt(i17, f77392d[sb2.charAt(i17)]);
            i17++;
        }
        char cCharAt = sb2.charAt(0);
        char[] cArr = f77394f;
        if (!m73791h(cArr, cCharAt)) {
            throw C17678m.m86252a();
        }
        StringBuilder sb3 = this.f77395a;
        if (!m73791h(cArr, sb3.charAt(sb3.length() - 1))) {
            throw C17678m.m86252a();
        }
        if (this.f77395a.length() <= 3) {
            throw C17678m.m86252a();
        }
        if (map == null || !map.containsKey(EnumC17670e.RETURN_CODABAR_START_END)) {
            StringBuilder sb4 = this.f77395a;
            sb4.deleteCharAt(sb4.length() - 1);
            this.f77395a.deleteCharAt(0);
        }
        int i18 = 0;
        for (int i19 = 0; i19 < iM73794j; i19++) {
            i18 += this.f77396b[i19];
        }
        float f10 = i18;
        while (iM73794j < i13) {
            i18 += this.f77396b[iM73794j];
            iM73794j++;
        }
        float f11 = i10;
        return new C17683r(this.f77395a.toString(), null, new C17685t[]{new C17685t(f10, f11), new C17685t(i18, f11)}, EnumC17666a.CODABAR);
    }

    /* JADX INFO: renamed from: i */
    public final void m73793i(int i10) {
        int[] iArr = this.f77396b;
        int i11 = this.f77397c;
        iArr[i11] = i10;
        int i12 = i11 + 1;
        this.f77397c = i12;
        if (i12 >= iArr.length) {
            int[] iArr2 = new int[i12 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.f77396b = iArr2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m73794j() throws C17678m {
        for (int i10 = 1; i10 < this.f77397c; i10 += 2) {
            int iM73796l = m73796l(i10);
            if (iM73796l != -1 && m73791h(f77394f, f77392d[iM73796l])) {
                int i11 = 0;
                for (int i12 = i10; i12 < i10 + 7; i12++) {
                    i11 += this.f77396b[i12];
                }
                if (i10 == 1 || this.f77396b[i10 - 1] >= i11 / 2) {
                    return i10;
                }
            }
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: k */
    public final void m73795k(C20164a c20164a) throws C17678m {
        int i10 = 0;
        this.f77397c = 0;
        int iM95404k = c20164a.m95404k(0);
        int iM95405l = c20164a.m95405l();
        if (iM95404k >= iM95405l) {
            throw C17678m.m86252a();
        }
        boolean z10 = true;
        while (iM95404k < iM95405l) {
            if (c20164a.m95401h(iM95404k) != z10) {
                i10++;
            } else {
                m73793i(i10);
                z10 = !z10;
                i10 = 1;
            }
            iM95404k++;
        }
        m73793i(i10);
    }

    /* JADX INFO: renamed from: l */
    public final int m73796l(int i10) {
        int i11 = i10 + 7;
        if (i11 >= this.f77397c) {
            return -1;
        }
        int[] iArr = this.f77396b;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        int i14 = Integer.MAX_VALUE;
        int i15 = 0;
        for (int i16 = i10; i16 < i11; i16 += 2) {
            int i17 = iArr[i16];
            if (i17 < i14) {
                i14 = i17;
            }
            if (i17 > i15) {
                i15 = i17;
            }
        }
        int i18 = (i14 + i15) / 2;
        int i19 = 0;
        for (int i20 = i10 + 1; i20 < i11; i20 += 2) {
            int i21 = iArr[i20];
            if (i21 < i12) {
                i12 = i21;
            }
            if (i21 > i19) {
                i19 = i21;
            }
        }
        int i22 = (i12 + i19) / 2;
        int i23 = 128;
        int i24 = 0;
        for (int i25 = 0; i25 < 7; i25++) {
            i23 >>= 1;
            if (iArr[i10 + i25] > ((i25 & 1) == 0 ? i18 : i22)) {
                i24 |= i23;
            }
        }
        while (true) {
            int[] iArr2 = f77393e;
            if (i13 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i13] == i24) {
                return i13;
            }
            i13++;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m73797m(int i10) throws C17678m {
        int[] iArr = new int[4];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int[] iArr2 = new int[4];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int length = this.f77395a.length() - 1;
        int i11 = i10;
        int i12 = 0;
        while (true) {
            int i13 = f77393e[this.f77395a.charAt(i12)];
            for (int i14 = 6; i14 >= 0; i14--) {
                int i15 = (i14 & 1) + ((i13 & 1) << 1);
                iArr[i15] = iArr[i15] + this.f77396b[i11 + i14];
                iArr2[i15] = iArr2[i15] + 1;
                i13 >>= 1;
            }
            if (i12 >= length) {
                break;
            }
            i11 += 8;
            i12++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i16 = 0; i16 < 2; i16++) {
            fArr2[i16] = 0.0f;
            int i17 = i16 + 2;
            float f10 = iArr[i16] / iArr2[i16];
            int i18 = iArr[i17];
            int i19 = iArr2[i17];
            float f11 = (f10 + (i18 / i19)) / 2.0f;
            fArr2[i17] = f11;
            fArr[i16] = f11;
            fArr[i17] = ((i18 * 2.0f) + 1.5f) / i19;
        }
        int i20 = i10;
        int i21 = 0;
        loop3: while (true) {
            int i22 = f77393e[this.f77395a.charAt(i21)];
            for (int i23 = 6; i23 >= 0; i23--) {
                int i24 = (i23 & 1) + ((i22 & 1) << 1);
                float f12 = this.f77396b[i20 + i23];
                if (f12 < fArr2[i24] || f12 > fArr[i24]) {
                    break loop3;
                }
                i22 >>= 1;
            }
            if (i21 >= length) {
                return;
            }
            i20 += 8;
            i21++;
        }
        throw C17678m.m86252a();
    }
}
