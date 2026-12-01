package p496nh;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p580qg.C17668c;
import p580qg.C17678m;
import p580qg.C17685t;
import p580qg.EnumC17670e;
import p732xg.C20165b;

/* JADX INFO: renamed from: nh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C16480a {

    /* JADX INFO: renamed from: a */
    public static final int[] f85953a = {0, 4, 1, 5};

    /* JADX INFO: renamed from: b */
    public static final int[] f85954b = {6, 2, 7, 3};

    /* JADX INFO: renamed from: c */
    public static final int[] f85955c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* JADX INFO: renamed from: d */
    public static final int[] f85956d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* JADX INFO: renamed from: a */
    public static void m82806a(C17685t[] c17685tArr, C17685t[] c17685tArr2, int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            c17685tArr[iArr[i10]] = c17685tArr2[i10];
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<C17685t[]> m82807b(boolean z10, C20165b c20165b) {
        int iM86265c;
        float fM86266d;
        ArrayList<C17685t[]> arrayList = new ArrayList();
        int iMax = 0;
        int i10 = 0;
        loop0: while (true) {
            int i11 = i10;
            while (iMax < c20165b.m95420i()) {
                C17685t[] c17685tArrM82811f = m82811f(c20165b, iMax, i10);
                if (c17685tArrM82811f[0] == null && c17685tArrM82811f[3] == null) {
                    if (i11 == 0) {
                        break;
                    }
                    for (C17685t[] c17685tArr : arrayList) {
                        C17685t c17685t = c17685tArr[1];
                        if (c17685t != null) {
                            iMax = (int) Math.max(iMax, c17685t.m86266d());
                        }
                        C17685t c17685t2 = c17685tArr[3];
                        if (c17685t2 != null) {
                            iMax = Math.max(iMax, (int) c17685t2.m86266d());
                        }
                    }
                    iMax += 5;
                    i10 = 0;
                } else {
                    arrayList.add(c17685tArrM82811f);
                    if (!z10) {
                        break loop0;
                    }
                    C17685t c17685t3 = c17685tArrM82811f[2];
                    if (c17685t3 != null) {
                        iM86265c = (int) c17685t3.m86265c();
                        fM86266d = c17685tArrM82811f[2].m86266d();
                    } else {
                        iM86265c = (int) c17685tArrM82811f[4].m86265c();
                        fM86266d = c17685tArrM82811f[4].m86266d();
                    }
                    iMax = (int) fM86266d;
                    i10 = iM86265c;
                    i11 = 1;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static C16481b m82808c(C17668c c17668c, Map<EnumC17670e, ?> map, boolean z10) throws C17678m {
        C20165b c20165bM86229a = c17668c.m86229a();
        List<C17685t[]> listM82807b = m82807b(z10, c20165bM86229a);
        if (listM82807b.isEmpty()) {
            c20165bM86229a = c20165bM86229a.clone();
            c20165bM86229a.m95424m();
            listM82807b = m82807b(z10, c20165bM86229a);
        }
        return new C16481b(c20165bM86229a, listM82807b);
    }

    /* JADX INFO: renamed from: d */
    public static int[] m82809d(C20165b c20165b, int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i13 = 0;
        while (c20165b.m95417f(i10, i11) && i10 > 0) {
            int i14 = i13 + 1;
            if (i13 >= 3) {
                break;
            }
            i10--;
            i13 = i14;
        }
        int length = iArr.length;
        int i15 = i10;
        int i16 = 0;
        boolean z10 = false;
        while (i10 < i12) {
            if (c20165b.m95417f(i10, i11) != z10) {
                iArr2[i16] = iArr2[i16] + 1;
            } else {
                if (i16 != length - 1) {
                    i16++;
                } else {
                    if (m82812g(iArr2, iArr) < 0.42f) {
                        return new int[]{i15, i10};
                    }
                    i15 += iArr2[0] + iArr2[1];
                    int i17 = i16 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i17);
                    iArr2[i17] = 0;
                    iArr2[i16] = 0;
                    i16--;
                }
                iArr2[i16] = 1;
                z10 = !z10;
            }
            i10++;
        }
        if (i16 != length - 1 || m82812g(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i15, i10 - 1};
    }

    /* JADX INFO: renamed from: e */
    public static C17685t[] m82810e(C20165b c20165b, int i10, int i11, int i12, int i13, int[] iArr) {
        int i14;
        boolean z10;
        int[] iArrM82809d;
        C17685t[] c17685tArr = new C17685t[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i15 = i12;
        while (true) {
            if (i15 >= i10) {
                i14 = i15;
                z10 = false;
                break;
            }
            int[] iArrM82809d2 = m82809d(c20165b, i13, i15, i11, iArr2, iArr3);
            if (iArrM82809d2 != null) {
                int[] iArr4 = iArrM82809d2;
                while (true) {
                    i14 = i15;
                    if (i14 <= 0 || (iArrM82809d = m82809d(c20165b, i13, (i15 = i14 - 1), i11, iArr, iArr3)) == null) {
                        break;
                    }
                    iArr4 = iArrM82809d;
                }
                float f10 = i14;
                c17685tArr[0] = new C17685t(iArr4[0], f10);
                c17685tArr[1] = new C17685t(iArr4[1], f10);
                z10 = true;
                break;
            }
            i15 += 5;
            iArr2 = iArr;
        }
        int i16 = i14 + 1;
        if (z10) {
            int[] iArr5 = {(int) c17685tArr[0].m86265c(), (int) c17685tArr[1].m86265c()};
            int i17 = i16;
            int i18 = 0;
            while (i17 < i10) {
                int[] iArrM82809d3 = m82809d(c20165b, iArr5[0], i17, i11, iArr, iArr3);
                if (iArrM82809d3 != null && Math.abs(iArr5[0] - iArrM82809d3[0]) < 5 && Math.abs(iArr5[1] - iArrM82809d3[1]) < 5) {
                    iArr5 = iArrM82809d3;
                    i18 = 0;
                } else {
                    if (i18 > 25) {
                        break;
                    }
                    i18++;
                }
                i17++;
            }
            i16 = i17 - (i18 + 1);
            float f11 = i16;
            c17685tArr[2] = new C17685t(iArr5[0], f11);
            c17685tArr[3] = new C17685t(iArr5[1], f11);
        }
        if (i16 - i14 < 10) {
            Arrays.fill(c17685tArr, (Object) null);
        }
        return c17685tArr;
    }

    /* JADX INFO: renamed from: f */
    public static C17685t[] m82811f(C20165b c20165b, int i10, int i11) {
        int iM95420i = c20165b.m95420i();
        int iM95423l = c20165b.m95423l();
        C17685t[] c17685tArr = new C17685t[8];
        int iM86266d = i10;
        int i12 = i11;
        m82806a(c17685tArr, m82810e(c20165b, iM95420i, iM95423l, iM86266d, i12, f85955c), f85953a);
        C17685t c17685t = c17685tArr[4];
        if (c17685t != null) {
            int iM86265c = (int) c17685t.m86265c();
            iM86266d = (int) c17685tArr[4].m86266d();
            i12 = iM86265c;
        }
        m82806a(c17685tArr, m82810e(c20165b, iM95420i, iM95423l, iM86266d, i12, f85956d), f85954b);
        return c17685tArr;
    }

    /* JADX INFO: renamed from: g */
    public static float m82812g(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f10 = i10;
        float f11 = f10 / i11;
        float f12 = 0.8f * f11;
        float f13 = LlmConfig.TEMPERATURE_MIN;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            float f14 = iArr2[i13] * f11;
            float f15 = i14;
            float f16 = f15 > f14 ? f15 - f14 : f14 - f15;
            if (f16 > f12) {
                return Float.POSITIVE_INFINITY;
            }
            f13 += f16;
        }
        return f13 / f10;
    }
}
