package p627sp;

import java.io.IOException;
import p614rp.AbstractC18255v;
import p614rp.C18231j;
import p614rp.InterfaceC18262y0;

/* JADX INFO: renamed from: sp.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C18534h extends AbstractC18255v {

    /* JADX INFO: renamed from: a */
    public final long f94300a;

    /* JADX INFO: renamed from: b */
    public final boolean f94301b;

    /* JADX INFO: renamed from: c */
    public long f94302c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18534h(InterfaceC18262y0 interfaceC18262y0, long j10, boolean z10) {
        super(interfaceC18262y0);
        interfaceC18262y0.getClass();
        this.f94300a = j10;
        this.f94301b = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m89877c(C18231j c18231j, long j10) throws IOException {
        C18231j c18231j2 = new C18231j();
        c18231j2.mo88658r0(c18231j);
        c18231j.write(c18231j2, j10);
        c18231j2.m88639g();
    }

    @Override // p614rp.AbstractC18255v, p614rp.InterfaceC18262y0
    public long read(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        long j11 = this.f94302c;
        long j12 = this.f94300a;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f94301b) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long j14 = super.read(c18231j, j10);
        if (j14 != -1) {
            this.f94302c += j14;
        }
        long j15 = this.f94302c;
        long j16 = this.f94300a;
        if ((j15 >= j16 || j14 != -1) && j15 <= j16) {
            return j14;
        }
        if (j14 > 0 && j15 > j16) {
            m89877c(c18231j, c18231j.size() - (this.f94302c - this.f94300a));
        }
        throw new IOException("expected " + this.f94300a + " bytes but got " + this.f94302c);
    }
}
