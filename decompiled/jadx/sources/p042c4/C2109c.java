package p042c4;

import java.nio.ByteBuffer;
import p567q2.C17593z;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p672v3.AbstractC19205c;
import p672v3.C19204b;

/* JADX INFO: renamed from: c4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2109c extends AbstractC19205c {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f9720a = new C18615i0();

    /* JADX INFO: renamed from: b */
    public final C18613h0 f9721b = new C18613h0();

    /* JADX INFO: renamed from: c */
    public C18627o0 f9722c;

    @Override // p672v3.AbstractC19205c
    /* JADX INFO: renamed from: b */
    public C17593z mo687b(C19204b c19204b, ByteBuffer byteBuffer) {
        C17593z.a c2111e;
        C18627o0 c18627o0 = this.f9722c;
        if (c18627o0 == null || c19204b.f97108j != c18627o0.m90230f()) {
            C18627o0 c18627o1 = new C18627o0(c19204b.f98247f);
            this.f9722c = c18627o1;
            c18627o1.m90225a(c19204b.f98247f - c19204b.f97108j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f9720a.m90109Y(bArrArray, iLimit);
        this.f9721b.m90072o(bArrArray, iLimit);
        this.f9721b.m90075r(39);
        long jM90065h = (((long) this.f9721b.m90065h(1)) << 32) | ((long) this.f9721b.m90065h(32));
        this.f9721b.m90075r(20);
        int iM90065h = this.f9721b.m90065h(12);
        int iM90065h2 = this.f9721b.m90065h(8);
        this.f9720a.m90114b0(14);
        if (iM90065h2 == 0) {
            c2111e = new C2111e();
        } else if (iM90065h2 == 255) {
            c2111e = C2107a.m9071b(this.f9720a, iM90065h, jM90065h);
        } else if (iM90065h2 == 4) {
            c2111e = C2112f.m9073b(this.f9720a);
        } else if (iM90065h2 != 5) {
            c2111e = iM90065h2 != 6 ? null : C2113g.m9076b(this.f9720a, jM90065h, this.f9722c);
        } else {
            c2111e = C2110d.m9072b(this.f9720a, jM90065h, this.f9722c);
        }
        return c2111e == null ? new C17593z(new C17593z.a[0]) : new C17593z(c2111e);
    }
}
