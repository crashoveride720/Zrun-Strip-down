package p495nd;

import java.util.ArrayList;
import java.util.zip.Inflater;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15703m0;

/* JADX INFO: renamed from: nd.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C16455f {
    /* JADX INFO: renamed from: a */
    public static C16454e m82731a(byte[] bArr, int i10) {
        ArrayList<C16454e.a> arrayListM82736f;
        C15681b0 c15681b0 = new C15681b0(bArr);
        try {
            arrayListM82736f = m82733c(c15681b0) ? m82736f(c15681b0) : m82735e(c15681b0);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListM82736f = null;
        }
        if (arrayListM82736f == null) {
            return null;
        }
        int size = arrayListM82736f.size();
        if (size == 1) {
            return new C16454e(arrayListM82736f.get(0), i10);
        }
        if (size != 2) {
            return null;
        }
        return new C16454e(arrayListM82736f.get(0), arrayListM82736f.get(1), i10);
    }

    /* JADX INFO: renamed from: b */
    public static int m82732b(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m82733c(C15681b0 c15681b0) {
        c15681b0.m80435Q(4);
        int iM80449n = c15681b0.m80449n();
        c15681b0.m80434P(0);
        return iM80449n == 1886547818;
    }

    /* JADX INFO: renamed from: d */
    public static C16454e.a m82734d(C15681b0 c15681b0) {
        int iM80449n = c15681b0.m80449n();
        C16454e.a aVar = null;
        if (iM80449n > 10000) {
            return null;
        }
        float[] fArr = new float[iM80449n];
        for (int i10 = 0; i10 < iM80449n; i10++) {
            fArr[i10] = c15681b0.m80448m();
        }
        int iM80449n2 = c15681b0.m80449n();
        if (iM80449n2 > 32000) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iM80449n) * 2.0d) / dLog);
        C15679a0 c15679a0 = new C15679a0(c15681b0.m80439d());
        int i11 = 8;
        c15679a0.m80413p(c15681b0.m80440e() * 8);
        float[] fArr2 = new float[iM80449n2 * 5];
        int[] iArr = new int[5];
        int i12 = 0;
        int i13 = 0;
        while (i12 < iM80449n2) {
            C16454e.a aVar2 = aVar;
            int i14 = 0;
            while (i14 < 5) {
                int iM82732b = iArr[i14] + m82732b(c15679a0.m80405h(iCeil));
                if (iM82732b >= iM80449n || iM82732b < 0) {
                    return aVar2;
                }
                fArr2[i13] = fArr[iM82732b];
                iArr[i14] = iM82732b;
                i14++;
                i13++;
            }
            i12++;
            aVar = aVar2;
        }
        C16454e.a aVar3 = aVar;
        c15679a0.m80413p((c15679a0.m80402e() + 7) & (-8));
        int i15 = 32;
        int iM80405h = c15679a0.m80405h(32);
        C16454e.b[] bVarArr = new C16454e.b[iM80405h];
        int i16 = 0;
        while (i16 < iM80405h) {
            int iM80405h2 = c15679a0.m80405h(i11);
            int iM80405h3 = c15679a0.m80405h(i11);
            int iM80405h4 = c15679a0.m80405h(i15);
            if (iM80405h4 > 128000) {
                return aVar3;
            }
            int i17 = iM80405h;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iM80449n2) * d10) / dLog);
            float[] fArr3 = new float[iM80405h4 * 3];
            float[] fArr4 = new float[iM80405h4 * 2];
            int i18 = 0;
            int i19 = 0;
            while (i18 < iM80405h4) {
                int iM82732b2 = i19 + m82732b(c15679a0.m80405h(iCeil2));
                if (iM82732b2 < 0 || iM82732b2 >= iM80449n2) {
                    return aVar3;
                }
                int i20 = i18 * 3;
                int i21 = iM82732b2 * 5;
                fArr3[i20] = fArr2[i21];
                fArr3[i20 + 1] = fArr2[i21 + 1];
                fArr3[i20 + 2] = fArr2[i21 + 2];
                int i22 = i18 * 2;
                fArr4[i22] = fArr2[i21 + 3];
                fArr4[i22 + 1] = fArr2[i21 + 4];
                i18++;
                i19 = iM82732b2;
            }
            bVarArr[i16] = new C16454e.b(iM80405h2, fArr3, fArr4, iM80405h3);
            i16++;
            iM80405h = i17;
            i15 = 32;
            d10 = 2.0d;
            i11 = 8;
        }
        return new C16454e.a(bVarArr);
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList<C16454e.a> m82735e(C15681b0 c15681b0) {
        if (c15681b0.m80422D() != 0) {
            return null;
        }
        c15681b0.m80435Q(7);
        int iM80449n = c15681b0.m80449n();
        if (iM80449n == 1684433976) {
            C15681b0 c15681b1 = new C15681b0();
            Inflater inflater = new Inflater(true);
            try {
                if (!C15703m0.m80639l0(c15681b0, c15681b1, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                c15681b0 = c15681b1;
            } catch (Throwable th2) {
                inflater.end();
                throw th2;
            }
        } else if (iM80449n != 1918990112) {
            return null;
        }
        return m82737g(c15681b0);
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList<C16454e.a> m82736f(C15681b0 c15681b0) {
        int iM80449n;
        c15681b0.m80435Q(8);
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        while (iM80440e < iM80441f && (iM80449n = c15681b0.m80449n() + iM80440e) > iM80440e && iM80449n <= iM80441f) {
            int iM80449n2 = c15681b0.m80449n();
            if (iM80449n2 == 2037673328 || iM80449n2 == 1836279920) {
                c15681b0.m80433O(iM80449n);
                return m82735e(c15681b0);
            }
            c15681b0.m80434P(iM80449n);
            iM80440e = iM80449n;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList<C16454e.a> m82737g(C15681b0 c15681b0) {
        ArrayList<C16454e.a> arrayList = new ArrayList<>();
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        while (iM80440e < iM80441f) {
            int iM80449n = c15681b0.m80449n() + iM80440e;
            if (iM80449n <= iM80440e || iM80449n > iM80441f) {
                return null;
            }
            if (c15681b0.m80449n() == 1835365224) {
                C16454e.a aVarM82734d = m82734d(c15681b0);
                if (aVarM82734d == null) {
                    return null;
                }
                arrayList.add(aVarM82734d);
            }
            c15681b0.m80434P(iM80449n);
            iM80440e = iM80449n;
        }
        return arrayList;
    }
}
