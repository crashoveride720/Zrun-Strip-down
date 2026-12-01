package id;

import android.util.Pair;
import java.util.Arrays;
import kg.AbstractC15407z;
import p456ld.C15703m0;
import p456ld.C15714w;
import p603rc.C18077o0;
import p603rc.C18081q0;
import p603rc.InterfaceC18082r;
import p640tb.AbstractC18809l3;
import p640tb.C18759b3;
import p640tb.C18834q3;
import p640tb.C18835r;
import p640tb.InterfaceC18754a3;

/* JADX INFO: renamed from: id.s */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14605s extends AbstractC14586a0 {

    /* JADX INFO: renamed from: c */
    public a f79968c;

    /* JADX INFO: renamed from: id.s$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f79969a;

        /* JADX INFO: renamed from: b */
        public final String[] f79970b;

        /* JADX INFO: renamed from: c */
        public final int[] f79971c;

        /* JADX INFO: renamed from: d */
        public final C18081q0[] f79972d;

        /* JADX INFO: renamed from: e */
        public final int[] f79973e;

        /* JADX INFO: renamed from: f */
        public final int[][][] f79974f;

        /* JADX INFO: renamed from: g */
        public final C18081q0 f79975g;

        public a(String[] strArr, int[] iArr, C18081q0[] c18081q0Arr, int[] iArr2, int[][][] iArr3, C18081q0 c18081q0) {
            this.f79970b = strArr;
            this.f79971c = iArr;
            this.f79972d = c18081q0Arr;
            this.f79974f = iArr3;
            this.f79973e = iArr2;
            this.f79975g = c18081q0;
            this.f79969a = iArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m76074a(int i10, int i11, boolean z10) {
            int i12 = this.f79972d[i10].m88225b(i11).f92957a;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int iM76080g = m76080g(i10, i11, i14);
                if (iM76080g == 4 || (z10 && iM76080g == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return m76075b(i10, i11, Arrays.copyOf(iArr, i13));
        }

        /* JADX INFO: renamed from: b */
        public int m76075b(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f79972d[i10].m88225b(i11).m88217b(iArr[i12]).f95614l;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !C15703m0.m80620c(str, str2);
                }
                iMin = Math.min(iMin, InterfaceC18754a3.m90927n(this.f79974f[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f79973e[i10]) : iMin;
        }

        /* JADX INFO: renamed from: c */
        public int m76076c(int i10, int i11, int i12) {
            return this.f79974f[i10][i11][i12];
        }

        /* JADX INFO: renamed from: d */
        public int m76077d() {
            return this.f79969a;
        }

        /* JADX INFO: renamed from: e */
        public int m76078e(int i10) {
            return this.f79971c[i10];
        }

        /* JADX INFO: renamed from: f */
        public C18081q0 m76079f(int i10) {
            return this.f79972d[i10];
        }

        /* JADX INFO: renamed from: g */
        public int m76080g(int i10, int i11, int i12) {
            return InterfaceC18754a3.m90922A(m76076c(i10, i11, i12));
        }

        /* JADX INFO: renamed from: h */
        public C18081q0 m76081h() {
            return this.f79975g;
        }
    }

    /* JADX INFO: renamed from: i */
    public static C18834q3 m76070i(InterfaceC14606t[] interfaceC14606tArr, a aVar) {
        AbstractC15407z.a aVar2 = new AbstractC15407z.a();
        for (int i10 = 0; i10 < aVar.m76077d(); i10++) {
            C18081q0 c18081q0M76079f = aVar.m76079f(i10);
            InterfaceC14606t interfaceC14606t = interfaceC14606tArr[i10];
            for (int i11 = 0; i11 < c18081q0M76079f.f92968a; i11++) {
                C18077o0 c18077o0M88225b = c18081q0M76079f.m88225b(i11);
                int i12 = c18077o0M88225b.f92957a;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                for (int i13 = 0; i13 < c18077o0M88225b.f92957a; i13++) {
                    iArr[i13] = aVar.m76080g(i10, i11, i13);
                    zArr[i13] = (interfaceC14606t == null || !interfaceC14606t.mo75946h().equals(c18077o0M88225b) || interfaceC14606t.mo75945c(i13) == -1) ? false : true;
                }
                aVar2.mo79454a(new C18834q3.a(c18077o0M88225b, iArr, aVar.m76078e(i10), zArr));
            }
        }
        C18081q0 c18081q0M76081h = aVar.m76081h();
        for (int i14 = 0; i14 < c18081q0M76081h.f92968a; i14++) {
            C18077o0 c18077o0M88225b2 = c18081q0M76081h.m88225b(i14);
            int[] iArr2 = new int[c18077o0M88225b2.f92957a];
            Arrays.fill(iArr2, 0);
            aVar2.mo79454a(new C18834q3.a(c18077o0M88225b2, iArr2, C15714w.m80736i(c18077o0M88225b2.m88217b(0).f95614l), new boolean[c18077o0M88225b2.f92957a]));
        }
        return new C18834q3(aVar2.m79747m());
    }

    /* JADX INFO: renamed from: j */
    public static int m76071j(InterfaceC18754a3[] interfaceC18754a3Arr, C18077o0 c18077o0, int[] iArr, boolean z10) throws C18835r {
        int length = interfaceC18754a3Arr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < interfaceC18754a3Arr.length; i11++) {
            InterfaceC18754a3 interfaceC18754a3 = interfaceC18754a3Arr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < c18077o0.f92957a; i12++) {
                iMax = Math.max(iMax, InterfaceC18754a3.m90922A(interfaceC18754a3.mo45235b(c18077o0.m88217b(i12))));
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

    /* JADX INFO: renamed from: k */
    public static int[] m76072k(InterfaceC18754a3 interfaceC18754a3, C18077o0 c18077o0) throws C18835r {
        int[] iArr = new int[c18077o0.f92957a];
        for (int i10 = 0; i10 < c18077o0.f92957a; i10++) {
            iArr[i10] = interfaceC18754a3.mo45235b(c18077o0.m88217b(i10));
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public static int[] m76073l(InterfaceC18754a3[] interfaceC18754a3Arr) throws C18835r {
        int length = interfaceC18754a3Arr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = interfaceC18754a3Arr[i10].mo77033w();
        }
        return iArr;
    }

    @Override // id.AbstractC14586a0
    /* JADX INFO: renamed from: f */
    public final void mo75935f(Object obj) {
        this.f79968c = (a) obj;
    }

    @Override // id.AbstractC14586a0
    /* JADX INFO: renamed from: g */
    public final C14588b0 mo75936g(InterfaceC18754a3[] interfaceC18754a3Arr, C18081q0 c18081q0, InterfaceC18082r.b bVar, AbstractC18809l3 abstractC18809l3) throws C18835r {
        int[] iArr = new int[interfaceC18754a3Arr.length + 1];
        int length = interfaceC18754a3Arr.length + 1;
        C18077o0[][] c18077o0Arr = new C18077o0[length][];
        int[][][] iArr2 = new int[interfaceC18754a3Arr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = c18081q0.f92968a;
            c18077o0Arr[i10] = new C18077o0[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrM76073l = m76073l(interfaceC18754a3Arr);
        for (int i12 = 0; i12 < c18081q0.f92968a; i12++) {
            C18077o0 c18077o0M88225b = c18081q0.m88225b(i12);
            int iM76071j = m76071j(interfaceC18754a3Arr, c18077o0M88225b, iArr, C15714w.m80736i(c18077o0M88225b.m88217b(0).f95614l) == 5);
            int[] iArrM76072k = iM76071j == interfaceC18754a3Arr.length ? new int[c18077o0M88225b.f92957a] : m76072k(interfaceC18754a3Arr[iM76071j], c18077o0M88225b);
            int i13 = iArr[iM76071j];
            c18077o0Arr[iM76071j][i13] = c18077o0M88225b;
            iArr2[iM76071j][i13] = iArrM76072k;
            iArr[iM76071j] = i13 + 1;
        }
        C18081q0[] c18081q0Arr = new C18081q0[interfaceC18754a3Arr.length];
        String[] strArr = new String[interfaceC18754a3Arr.length];
        int[] iArr3 = new int[interfaceC18754a3Arr.length];
        for (int i14 = 0; i14 < interfaceC18754a3Arr.length; i14++) {
            int i15 = iArr[i14];
            c18081q0Arr[i14] = new C18081q0((C18077o0[]) C15703m0.m80667z0(c18077o0Arr[i14], i15));
            iArr2[i14] = (int[][]) C15703m0.m80667z0(iArr2[i14], i15);
            strArr[i14] = interfaceC18754a3Arr[i14].getName();
            iArr3[i14] = interfaceC18754a3Arr[i14].mo90930f();
        }
        a aVar = new a(strArr, iArr3, c18081q0Arr, iArrM76073l, iArr2, new C18081q0((C18077o0[]) C15703m0.m80667z0(c18077o0Arr[interfaceC18754a3Arr.length], iArr[interfaceC18754a3Arr.length])));
        Pair<C18759b3[], InterfaceC14603q[]> pairMo75980m = mo75980m(aVar, iArr2, iArrM76073l, bVar, abstractC18809l3);
        return new C14588b0((C18759b3[]) pairMo75980m.first, (InterfaceC14603q[]) pairMo75980m.second, m76070i((InterfaceC14606t[]) pairMo75980m.second, aVar), aVar);
    }

    /* JADX INFO: renamed from: m */
    public abstract Pair<C18759b3[], InterfaceC14603q[]> mo75980m(a aVar, int[][][] iArr, int[] iArr2, InterfaceC18082r.b bVar, AbstractC18809l3 abstractC18809l3) throws C18835r;
}
