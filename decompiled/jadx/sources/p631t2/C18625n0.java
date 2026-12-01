package p631t2;

import java.util.Arrays;

/* JADX INFO: renamed from: t2.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18625n0<V> {

    /* JADX INFO: renamed from: a */
    public long[] f94481a;

    /* JADX INFO: renamed from: b */
    public V[] f94482b;

    /* JADX INFO: renamed from: c */
    public int f94483c;

    /* JADX INFO: renamed from: d */
    public int f94484d;

    public C18625n0(int i10) {
        this.f94481a = new long[i10];
        this.f94482b = (V[]) m90208f(i10);
    }

    /* JADX INFO: renamed from: f */
    public static <V> V[] m90208f(int i10) {
        return (V[]) new Object[i10];
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m90209a(long j10, V v10) {
        m90212d(j10);
        m90213e();
        m90210b(j10, v10);
    }

    /* JADX INFO: renamed from: b */
    public final void m90210b(long j10, V v10) {
        int i10 = this.f94483c;
        int i11 = this.f94484d;
        V[] vArr = this.f94482b;
        int length = (i10 + i11) % vArr.length;
        this.f94481a[length] = j10;
        vArr[length] = v10;
        this.f94484d = i11 + 1;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m90211c() {
        this.f94483c = 0;
        this.f94484d = 0;
        Arrays.fill(this.f94482b, (Object) null);
    }

    /* JADX INFO: renamed from: d */
    public final void m90212d(long j10) {
        int i10 = this.f94484d;
        if (i10 > 0) {
            if (j10 <= this.f94481a[((this.f94483c + i10) - 1) % this.f94482b.length]) {
                m90211c();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m90213e() {
        int length = this.f94482b.length;
        if (this.f94484d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) m90208f(i10);
        int i11 = this.f94483c;
        int i12 = length - i11;
        System.arraycopy(this.f94481a, i11, jArr, 0, i12);
        System.arraycopy(this.f94482b, this.f94483c, vArr, 0, i12);
        int i13 = this.f94483c;
        if (i13 > 0) {
            System.arraycopy(this.f94481a, 0, jArr, i12, i13);
            System.arraycopy(this.f94482b, 0, vArr, i12, this.f94483c);
        }
        this.f94481a = jArr;
        this.f94482b = vArr;
        this.f94483c = 0;
    }

    /* JADX INFO: renamed from: g */
    public final V m90214g(long j10, boolean z10) {
        V vM90217j = null;
        long j11 = Long.MAX_VALUE;
        while (this.f94484d > 0) {
            long j12 = j10 - this.f94481a[this.f94483c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vM90217j = m90217j();
            j11 = j12;
        }
        return vM90217j;
    }

    /* JADX INFO: renamed from: h */
    public synchronized V m90215h() {
        return this.f94484d == 0 ? null : m90217j();
    }

    /* JADX INFO: renamed from: i */
    public synchronized V m90216i(long j10) {
        return m90214g(j10, true);
    }

    /* JADX INFO: renamed from: j */
    public final V m90217j() {
        C18598a.m90018g(this.f94484d > 0);
        V[] vArr = this.f94482b;
        int i10 = this.f94483c;
        V v10 = vArr[i10];
        vArr[i10] = null;
        this.f94483c = (i10 + 1) % vArr.length;
        this.f94484d--;
        return v10;
    }

    /* JADX INFO: renamed from: k */
    public synchronized int m90218k() {
        return this.f94484d;
    }

    public C18625n0() {
        this(10);
    }
}
