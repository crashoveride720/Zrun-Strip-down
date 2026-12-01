package p640tb;

import p456ld.C15678a;
import p456ld.C15703m0;
import p603rc.InterfaceC18082r;

/* JADX INFO: renamed from: tb.d2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18768d2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18082r.b f95315a;

    /* JADX INFO: renamed from: b */
    public final long f95316b;

    /* JADX INFO: renamed from: c */
    public final long f95317c;

    /* JADX INFO: renamed from: d */
    public final long f95318d;

    /* JADX INFO: renamed from: e */
    public final long f95319e;

    /* JADX INFO: renamed from: f */
    public final boolean f95320f;

    /* JADX INFO: renamed from: g */
    public final boolean f95321g;

    /* JADX INFO: renamed from: h */
    public final boolean f95322h;

    /* JADX INFO: renamed from: i */
    public final boolean f95323i;

    public C18768d2(InterfaceC18082r.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        C15678a.m80389a(!z13 || z11);
        C15678a.m80389a(!z12 || z11);
        if (z10 && (z11 || z12 || z13)) {
            z14 = false;
        }
        C15678a.m80389a(z14);
        this.f95315a = bVar;
        this.f95316b = j10;
        this.f95317c = j11;
        this.f95318d = j12;
        this.f95319e = j13;
        this.f95320f = z10;
        this.f95321g = z11;
        this.f95322h = z12;
        this.f95323i = z13;
    }

    /* JADX INFO: renamed from: a */
    public C18768d2 m91054a(long j10) {
        return j10 == this.f95317c ? this : new C18768d2(this.f95315a, this.f95316b, j10, this.f95318d, this.f95319e, this.f95320f, this.f95321g, this.f95322h, this.f95323i);
    }

    /* JADX INFO: renamed from: b */
    public C18768d2 m91055b(long j10) {
        return j10 == this.f95316b ? this : new C18768d2(this.f95315a, j10, this.f95317c, this.f95318d, this.f95319e, this.f95320f, this.f95321g, this.f95322h, this.f95323i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18768d2.class == obj.getClass()) {
            C18768d2 c18768d2 = (C18768d2) obj;
            if (this.f95316b == c18768d2.f95316b && this.f95317c == c18768d2.f95317c && this.f95318d == c18768d2.f95318d && this.f95319e == c18768d2.f95319e && this.f95320f == c18768d2.f95320f && this.f95321g == c18768d2.f95321g && this.f95322h == c18768d2.f95322h && this.f95323i == c18768d2.f95323i && C15703m0.m80620c(this.f95315a, c18768d2.f95315a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f95315a.hashCode()) * 31) + ((int) this.f95316b)) * 31) + ((int) this.f95317c)) * 31) + ((int) this.f95318d)) * 31) + ((int) this.f95319e)) * 31) + (this.f95320f ? 1 : 0)) * 31) + (this.f95321g ? 1 : 0)) * 31) + (this.f95322h ? 1 : 0)) * 31) + (this.f95323i ? 1 : 0);
    }
}
