package p359h3;

import android.util.Pair;
import java.util.Arrays;
import java.util.Objects;
import p321f3.C13527j1;
import p321f3.InterfaceC13505c0;
import p567q2.AbstractC17569k0;
import p567q2.C17571l0;
import p631t2.C18643w0;
import p745y2.C20471p0;
import p745y2.C20523y3;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: h3.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14115b0 extends AbstractC14121e0 {

    /* JADX INFO: renamed from: c */
    public a f77950c;

    /* JADX INFO: renamed from: h3.b0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f77951a;

        /* JADX INFO: renamed from: b */
        public final String[] f77952b;

        /* JADX INFO: renamed from: c */
        public final int[] f77953c;

        /* JADX INFO: renamed from: d */
        public final C13527j1[] f77954d;

        /* JADX INFO: renamed from: e */
        public final int[] f77955e;

        /* JADX INFO: renamed from: f */
        public final int[][][] f77956f;

        /* JADX INFO: renamed from: g */
        public final C13527j1 f77957g;

        public a(String[] strArr, int[] iArr, C13527j1[] c13527j1Arr, int[] iArr2, int[][][] iArr3, C13527j1 c13527j1) {
            this.f77952b = strArr;
            this.f77953c = iArr;
            this.f77954d = c13527j1Arr;
            this.f77956f = iArr3;
            this.f77955e = iArr2;
            this.f77957g = c13527j1;
            this.f77951a = iArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m74354a(int i10, int i11, boolean z10) {
            int i12 = this.f77954d[i10].m72396b(i11).f89556a;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int iM74360g = m74360g(i10, i11, i14);
                if (iM74360g == 4 || (z10 && iM74360g == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return m74355b(i10, i11, Arrays.copyOf(iArr, i13));
        }

        /* JADX INFO: renamed from: b */
        public int m74355b(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f77954d[i10].m72396b(i11).m85769a(iArr[i12]).f4704o;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !Objects.equals(str, str2);
                }
                iMin = Math.min(iMin, InterfaceC20518x3.m96836n(this.f77956f[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f77955e[i10]) : iMin;
        }

        /* JADX INFO: renamed from: c */
        public int m74356c(int i10, int i11, int i12) {
            return this.f77956f[i10][i11][i12];
        }

        /* JADX INFO: renamed from: d */
        public int m74357d() {
            return this.f77951a;
        }

        /* JADX INFO: renamed from: e */
        public int m74358e(int i10) {
            return this.f77953c[i10];
        }

        /* JADX INFO: renamed from: f */
        public C13527j1 m74359f(int i10) {
            return this.f77954d[i10];
        }

        /* JADX INFO: renamed from: g */
        public int m74360g(int i10, int i11, int i12) {
            return InterfaceC20518x3.m96828A(m74356c(i10, i11, i12));
        }

        /* JADX INFO: renamed from: h */
        public C13527j1 m74361h() {
            return this.f77957g;
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m74348l(InterfaceC20518x3[] interfaceC20518x3Arr, C17571l0 c17571l0, int[] iArr, boolean z10) throws C20471p0 {
        int length = interfaceC20518x3Arr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < interfaceC20518x3Arr.length; i11++) {
            InterfaceC20518x3 interfaceC20518x3 = interfaceC20518x3Arr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < c17571l0.f89556a; i12++) {
                iMax = Math.max(iMax, InterfaceC20518x3.m96828A(interfaceC20518x3.mo9055b(c17571l0.m85769a(i12))));
            }
            boolean z12 = iArr[i11] == 0;
            if (iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) {
                length = i11;
                z11 = z12;
                i10 = iMax;
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: m */
    public static int[] m74349m(InterfaceC20518x3 interfaceC20518x3, C17571l0 c17571l0) throws C20471p0 {
        int[] iArr = new int[c17571l0.f89556a];
        for (int i10 = 0; i10 < c17571l0.f89556a; i10++) {
            iArr[i10] = interfaceC20518x3.mo9055b(c17571l0.m85769a(i10));
        }
        return iArr;
    }

    /* JADX INFO: renamed from: n */
    public static int[] m74350n(InterfaceC20518x3[] interfaceC20518x3Arr) throws C20471p0 {
        int length = interfaceC20518x3Arr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = interfaceC20518x3Arr[i10].mo69940w();
        }
        return iArr;
    }

    @Override // p359h3.AbstractC14121e0
    /* JADX INFO: renamed from: h */
    public final void mo74351h(Object obj) {
        this.f77950c = (a) obj;
    }

    @Override // p359h3.AbstractC14121e0
    /* JADX INFO: renamed from: j */
    public final C14123f0 mo74352j(InterfaceC20518x3[] interfaceC20518x3Arr, C13527j1 c13527j1, InterfaceC13505c0.b bVar, AbstractC17569k0 abstractC17569k0) throws C20471p0 {
        int[] iArr = new int[interfaceC20518x3Arr.length + 1];
        int length = interfaceC20518x3Arr.length + 1;
        C17571l0[][] c17571l0Arr = new C17571l0[length][];
        int[][][] iArr2 = new int[interfaceC20518x3Arr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = c13527j1.f75720a;
            c17571l0Arr[i10] = new C17571l0[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrM74350n = m74350n(interfaceC20518x3Arr);
        for (int i12 = 0; i12 < c13527j1.f75720a; i12++) {
            C17571l0 c17571l0M72396b = c13527j1.m72396b(i12);
            int iM74348l = m74348l(interfaceC20518x3Arr, c17571l0M72396b, iArr, c17571l0M72396b.f89558c == 5);
            int[] iArrM74349m = iM74348l == interfaceC20518x3Arr.length ? new int[c17571l0M72396b.f89556a] : m74349m(interfaceC20518x3Arr[iM74348l], c17571l0M72396b);
            int i13 = iArr[iM74348l];
            c17571l0Arr[iM74348l][i13] = c17571l0M72396b;
            iArr2[iM74348l][i13] = iArrM74349m;
            iArr[iM74348l] = i13 + 1;
        }
        C13527j1[] c13527j1Arr = new C13527j1[interfaceC20518x3Arr.length];
        String[] strArr = new String[interfaceC20518x3Arr.length];
        int[] iArr3 = new int[interfaceC20518x3Arr.length];
        for (int i14 = 0; i14 < interfaceC20518x3Arr.length; i14++) {
            int i15 = iArr[i14];
            c13527j1Arr[i14] = new C13527j1((C17571l0[]) C18643w0.m90381P0(c17571l0Arr[i14], i15));
            iArr2[i14] = (int[][]) C18643w0.m90381P0(iArr2[i14], i15);
            strArr[i14] = interfaceC20518x3Arr[i14].getName();
            iArr3[i14] = interfaceC20518x3Arr[i14].mo96434f();
        }
        a aVar = new a(strArr, iArr3, c13527j1Arr, iArrM74350n, iArr2, new C13527j1((C17571l0[]) C18643w0.m90381P0(c17571l0Arr[interfaceC20518x3Arr.length], iArr[interfaceC20518x3Arr.length])));
        Pair<C20523y3[], InterfaceC14142y[]> pairMo74353o = mo74353o(aVar, iArr2, iArrM74350n, bVar, abstractC17569k0);
        return new C14123f0((C20523y3[]) pairMo74353o.first, (InterfaceC14142y[]) pairMo74353o.second, C14119d0.m74363a(aVar, (InterfaceC14117c0[]) pairMo74353o.second), aVar);
    }

    /* JADX INFO: renamed from: o */
    public abstract Pair<C20523y3[], InterfaceC14142y[]> mo74353o(a aVar, int[][][] iArr, int[] iArr2, InterfaceC13505c0.b bVar, AbstractC17569k0 abstractC17569k0) throws C20471p0;
}
