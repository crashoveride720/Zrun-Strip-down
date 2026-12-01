package p456ld;

import java.util.Arrays;

/* JADX INFO: renamed from: ld.i0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15695i0<V> {

    /* JADX INFO: renamed from: a */
    public long[] f83803a;

    /* JADX INFO: renamed from: b */
    public V[] f83804b;

    /* JADX INFO: renamed from: c */
    public int f83805c;

    /* JADX INFO: renamed from: d */
    public int f83806d;

    public C15695i0(int i10) {
        this.f83803a = new long[i10];
        this.f83804b = (V[]) m80530f(i10);
    }

    /* JADX INFO: renamed from: f */
    public static <V> V[] m80530f(int i10) {
        return (V[]) new Object[i10];
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m80531a(long j10, V v10) {
        m80534d(j10);
        m80535e();
        m80532b(j10, v10);
    }

    /* JADX INFO: renamed from: b */
    public final void m80532b(long j10, V v10) {
        int i10 = this.f83805c;
        int i11 = this.f83806d;
        V[] vArr = this.f83804b;
        int length = (i10 + i11) % vArr.length;
        this.f83803a[length] = j10;
        vArr[length] = v10;
        this.f83806d = i11 + 1;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m80533c() {
        this.f83805c = 0;
        this.f83806d = 0;
        Arrays.fill(this.f83804b, (Object) null);
    }

    /* JADX INFO: renamed from: d */
    public final void m80534d(long j10) {
        int i10 = this.f83806d;
        if (i10 > 0) {
            if (j10 <= this.f83803a[((this.f83805c + i10) - 1) % this.f83804b.length]) {
                m80533c();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m80535e() {
        int length = this.f83804b.length;
        if (this.f83806d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) m80530f(i10);
        int i11 = this.f83805c;
        int i12 = length - i11;
        System.arraycopy(this.f83803a, i11, jArr, 0, i12);
        System.arraycopy(this.f83804b, this.f83805c, vArr, 0, i12);
        int i13 = this.f83805c;
        if (i13 > 0) {
            System.arraycopy(this.f83803a, 0, jArr, i12, i13);
            System.arraycopy(this.f83804b, 0, vArr, i12, this.f83805c);
        }
        this.f83803a = jArr;
        this.f83804b = vArr;
        this.f83805c = 0;
    }

    /* JADX INFO: renamed from: g */
    public synchronized V m80536g(long j10) {
        return m80537h(j10, false);
    }

    /* JADX INFO: renamed from: h */
    public final V m80537h(long j10, boolean z10) {
        V vM80540k = null;
        long j11 = Long.MAX_VALUE;
        while (this.f83806d > 0) {
            long j12 = j10 - this.f83803a[this.f83805c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vM80540k = m80540k();
            j11 = j12;
        }
        return vM80540k;
    }

    /* JADX INFO: renamed from: i */
    public synchronized V m80538i() {
        return this.f83806d == 0 ? null : m80540k();
    }

    /* JADX INFO: renamed from: j */
    public synchronized V m80539j(long j10) {
        return m80537h(j10, true);
    }

    /* JADX INFO: renamed from: k */
    public final V m80540k() {
        C15678a.m80394f(this.f83806d > 0);
        V[] vArr = this.f83804b;
        int i10 = this.f83805c;
        V v10 = vArr[i10];
        vArr[i10] = null;
        this.f83805c = (i10 + 1) % vArr.length;
        this.f83806d--;
        return v10;
    }

    /* JADX INFO: renamed from: l */
    public synchronized int m80541l() {
        return this.f83806d;
    }

    public C15695i0() {
        this(10);
    }
}
