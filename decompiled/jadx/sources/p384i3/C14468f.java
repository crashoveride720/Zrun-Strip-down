package p384i3;

import java.util.Arrays;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: i3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C14468f implements InterfaceC14464b {

    /* JADX INFO: renamed from: a */
    public final boolean f79512a;

    /* JADX INFO: renamed from: b */
    public final int f79513b;

    /* JADX INFO: renamed from: c */
    public final byte[] f79514c;

    /* JADX INFO: renamed from: d */
    public int f79515d;

    /* JADX INFO: renamed from: e */
    public int f79516e;

    /* JADX INFO: renamed from: f */
    public int f79517f;

    /* JADX INFO: renamed from: g */
    public C14463a[] f79518g;

    public C14468f(boolean z10, int i10, int i11) {
        C18598a.m90012a(i10 > 0);
        C18598a.m90012a(i11 >= 0);
        this.f79512a = z10;
        this.f79513b = i10;
        this.f79517f = i11;
        this.f79518g = new C14463a[i11 + 100];
        if (i11 <= 0) {
            this.f79514c = null;
            return;
        }
        this.f79514c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f79518g[i12] = new C14463a(this.f79514c, i12 * i10);
        }
    }

    @Override // p384i3.InterfaceC14464b
    /* JADX INFO: renamed from: a */
    public synchronized C14463a mo75699a() {
        C14463a c14463a;
        try {
            this.f79516e++;
            int i10 = this.f79517f;
            if (i10 > 0) {
                C14463a[] c14463aArr = this.f79518g;
                int i11 = i10 - 1;
                this.f79517f = i11;
                c14463a = (C14463a) C18598a.m90016e(c14463aArr[i11]);
                this.f79518g[this.f79517f] = null;
            } else {
                c14463a = new C14463a(new byte[this.f79513b], 0);
                int i12 = this.f79516e;
                C14463a[] c14463aArr2 = this.f79518g;
                if (i12 > c14463aArr2.length) {
                    this.f79518g = (C14463a[]) Arrays.copyOf(c14463aArr2, c14463aArr2.length * 2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c14463a;
    }

    @Override // p384i3.InterfaceC14464b
    /* JADX INFO: renamed from: b */
    public synchronized void mo75700b() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, C18643w0.m90428j(this.f79515d, this.f79513b) - this.f79516e);
            int i11 = this.f79517f;
            if (iMax >= i11) {
                return;
            }
            if (this.f79514c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    C14463a c14463a = (C14463a) C18598a.m90016e(this.f79518g[i10]);
                    if (c14463a.f79502a == this.f79514c) {
                        i10++;
                    } else {
                        C14463a c14463a2 = (C14463a) C18598a.m90016e(this.f79518g[i12]);
                        if (c14463a2.f79502a != this.f79514c) {
                            i12--;
                        } else {
                            C14463a[] c14463aArr = this.f79518g;
                            c14463aArr[i10] = c14463a2;
                            c14463aArr[i12] = c14463a;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f79517f) {
                    return;
                }
            }
            Arrays.fill(this.f79518g, iMax, this.f79517f, (Object) null);
            this.f79517f = iMax;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p384i3.InterfaceC14464b
    /* JADX INFO: renamed from: c */
    public int mo75701c() {
        return this.f79513b;
    }

    @Override // p384i3.InterfaceC14464b
    /* JADX INFO: renamed from: d */
    public synchronized void mo75702d(InterfaceC14464b.a aVar) {
        while (aVar != null) {
            try {
                C14463a[] c14463aArr = this.f79518g;
                int i10 = this.f79517f;
                this.f79517f = i10 + 1;
                c14463aArr[i10] = aVar.mo72550a();
                this.f79516e--;
                aVar = aVar.next();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        notifyAll();
    }

    @Override // p384i3.InterfaceC14464b
    /* JADX INFO: renamed from: e */
    public synchronized void mo75703e(C14463a c14463a) {
        C14463a[] c14463aArr = this.f79518g;
        int i10 = this.f79517f;
        this.f79517f = i10 + 1;
        c14463aArr[i10] = c14463a;
        this.f79516e--;
        notifyAll();
    }

    /* JADX INFO: renamed from: f */
    public synchronized int m75716f() {
        return this.f79516e * this.f79513b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m75717g() {
        if (this.f79512a) {
            m75718h(0);
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m75718h(int i10) {
        boolean z10 = i10 < this.f79515d;
        this.f79515d = i10;
        if (z10) {
            mo75700b();
        }
    }

    public C14468f(boolean z10, int i10) {
        this(z10, i10, 0);
    }
}
