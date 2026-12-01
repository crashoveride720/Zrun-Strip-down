package p267cp;

import bo.InterfaceC2014e;
import java.util.Arrays;
import p035bp.InterfaceC2041k0;
import p267cp.AbstractC12884d;
import p739xn.C20221e0;
import p739xn.C20233o;

/* JADX INFO: renamed from: cp.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12880b<S extends AbstractC12884d<?>> {

    /* JADX INFO: renamed from: a */
    public S[] f73064a;

    /* JADX INFO: renamed from: b */
    public int f73065b;

    /* JADX INFO: renamed from: c */
    public int f73066c;

    /* JADX INFO: renamed from: d */
    public C12881b0 f73067d;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2041k0<Integer> m69709d() {
        C12881b0 c12881b0;
        synchronized (this) {
            c12881b0 = this.f73067d;
            if (c12881b0 == null) {
                c12881b0 = new C12881b0(this.f73065b);
                this.f73067d = c12881b0;
            }
        }
        return c12881b0;
    }

    /* JADX INFO: renamed from: i */
    public final S m69710i() {
        S s10;
        C12881b0 c12881b0;
        synchronized (this) {
            try {
                S[] sArr = this.f73064a;
                if (sArr == null) {
                    sArr = (S[]) mo8671k(2);
                    this.f73064a = sArr;
                } else if (this.f73065b >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    this.f73064a = (S[]) ((AbstractC12884d[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractC12884d[]) objArrCopyOf);
                }
                int i10 = this.f73066c;
                do {
                    s10 = sArr[i10];
                    if (s10 == null) {
                        s10 = (S) mo8670j();
                        sArr[i10] = s10;
                    }
                    i10++;
                    if (i10 >= sArr.length) {
                        i10 = 0;
                    }
                    s10.getClass();
                } while (!s10.mo8682a(this));
                this.f73066c = i10;
                this.f73065b++;
                c12881b0 = this.f73067d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c12881b0 != null) {
            c12881b0.m69715a0(1);
        }
        return s10;
    }

    /* JADX INFO: renamed from: j */
    public abstract S mo8670j();

    /* JADX INFO: renamed from: k */
    public abstract S[] mo8671k(int i10);

    /* JADX INFO: renamed from: l */
    public final void m69711l(S s10) {
        C12881b0 c12881b0;
        int i10;
        InterfaceC2014e<C20221e0>[] interfaceC2014eArrMo8683b;
        synchronized (this) {
            try {
                int i11 = this.f73065b - 1;
                this.f73065b = i11;
                c12881b0 = this.f73067d;
                if (i11 == 0) {
                    this.f73066c = 0;
                }
                s10.getClass();
                interfaceC2014eArrMo8683b = s10.mo8683b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (InterfaceC2014e<C20221e0> interfaceC2014e : interfaceC2014eArrMo8683b) {
            if (interfaceC2014e != null) {
                C20233o.a aVar = C20233o.f100018b;
                interfaceC2014e.resumeWith(C20233o.m95611b(C20221e0.f100007a));
            }
        }
        if (c12881b0 != null) {
            c12881b0.m69715a0(-1);
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m69712m() {
        return this.f73065b;
    }

    /* JADX INFO: renamed from: n */
    public final S[] m69713n() {
        return this.f73064a;
    }
}
