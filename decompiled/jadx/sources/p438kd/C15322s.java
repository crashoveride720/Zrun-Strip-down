package p438kd;

import java.util.Arrays;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: kd.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C15322s implements InterfaceC15294b {

    /* JADX INFO: renamed from: a */
    public final boolean f82816a;

    /* JADX INFO: renamed from: b */
    public final int f82817b;

    /* JADX INFO: renamed from: c */
    public final byte[] f82818c;

    /* JADX INFO: renamed from: d */
    public int f82819d;

    /* JADX INFO: renamed from: e */
    public int f82820e;

    /* JADX INFO: renamed from: f */
    public int f82821f;

    /* JADX INFO: renamed from: g */
    public C15292a[] f82822g;

    public C15322s(boolean z10, int i10, int i11) {
        C15678a.m80389a(i10 > 0);
        C15678a.m80389a(i11 >= 0);
        this.f82816a = z10;
        this.f82817b = i10;
        this.f82821f = i11;
        this.f82822g = new C15292a[i11 + 100];
        if (i11 <= 0) {
            this.f82818c = null;
            return;
        }
        this.f82818c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f82822g[i12] = new C15292a(this.f82818c, i12 * i10);
        }
    }

    @Override // p438kd.InterfaceC15294b
    /* JADX INFO: renamed from: a */
    public synchronized C15292a mo79141a() {
        C15292a c15292a;
        try {
            this.f82820e++;
            int i10 = this.f82821f;
            if (i10 > 0) {
                C15292a[] c15292aArr = this.f82822g;
                int i11 = i10 - 1;
                this.f82821f = i11;
                c15292a = (C15292a) C15678a.m80393e(c15292aArr[i11]);
                this.f82822g[this.f82821f] = null;
            } else {
                c15292a = new C15292a(new byte[this.f82817b], 0);
                int i12 = this.f82820e;
                C15292a[] c15292aArr2 = this.f82822g;
                if (i12 > c15292aArr2.length) {
                    this.f82822g = (C15292a[]) Arrays.copyOf(c15292aArr2, c15292aArr2.length * 2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c15292a;
    }

    @Override // p438kd.InterfaceC15294b
    /* JADX INFO: renamed from: b */
    public synchronized void mo79142b() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, C15703m0.m80638l(this.f82819d, this.f82817b) - this.f82820e);
            int i11 = this.f82821f;
            if (iMax >= i11) {
                return;
            }
            if (this.f82818c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    C15292a c15292a = (C15292a) C15678a.m80393e(this.f82822g[i10]);
                    if (c15292a.f82688a == this.f82818c) {
                        i10++;
                    } else {
                        C15292a c15292a2 = (C15292a) C15678a.m80393e(this.f82822g[i12]);
                        if (c15292a2.f82688a != this.f82818c) {
                            i12--;
                        } else {
                            C15292a[] c15292aArr = this.f82822g;
                            c15292aArr[i10] = c15292a2;
                            c15292aArr[i12] = c15292a;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f82821f) {
                    return;
                }
            }
            Arrays.fill(this.f82822g, iMax, this.f82821f, (Object) null);
            this.f82821f = iMax;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p438kd.InterfaceC15294b
    /* JADX INFO: renamed from: c */
    public int mo79143c() {
        return this.f82817b;
    }

    @Override // p438kd.InterfaceC15294b
    /* JADX INFO: renamed from: d */
    public synchronized void mo79144d(InterfaceC15294b.a aVar) {
        while (aVar != null) {
            try {
                C15292a[] c15292aArr = this.f82822g;
                int i10 = this.f82821f;
                this.f82821f = i10 + 1;
                c15292aArr[i10] = aVar.mo79146a();
                this.f82820e--;
                aVar = aVar.next();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        notifyAll();
    }

    @Override // p438kd.InterfaceC15294b
    /* JADX INFO: renamed from: e */
    public synchronized void mo79145e(C15292a c15292a) {
        C15292a[] c15292aArr = this.f82822g;
        int i10 = this.f82821f;
        this.f82821f = i10 + 1;
        c15292aArr[i10] = c15292a;
        this.f82820e--;
        notifyAll();
    }

    /* JADX INFO: renamed from: f */
    public synchronized int m79237f() {
        return this.f82820e * this.f82817b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m79238g() {
        if (this.f82816a) {
            m79239h(0);
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m79239h(int i10) {
        boolean z10 = i10 < this.f82819d;
        this.f82819d = i10;
        if (z10) {
            mo79142b();
        }
    }

    public C15322s(boolean z10, int i10) {
        this(z10, i10, 0);
    }
}
