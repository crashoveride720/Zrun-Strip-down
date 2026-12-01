package p649u4;

import p472m3.C15880k0;
import p472m3.InterfaceC15878j0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: u4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C18963e implements InterfaceC15878j0 {

    /* JADX INFO: renamed from: a */
    public final C18961c f96405a;

    /* JADX INFO: renamed from: b */
    public final int f96406b;

    /* JADX INFO: renamed from: c */
    public final long f96407c;

    /* JADX INFO: renamed from: d */
    public final long f96408d;

    /* JADX INFO: renamed from: e */
    public final long f96409e;

    public C18963e(C18961c c18961c, int i10, long j10, long j11) {
        this.f96405a = c18961c;
        this.f96406b = i10;
        this.f96407c = j10;
        long j12 = (j11 - j10) / ((long) c18961c.f96398e);
        this.f96408d = j12;
        this.f96409e = m92167a(j12);
    }

    /* JADX INFO: renamed from: a */
    public final long m92167a(long j10) {
        return C18643w0.m90393V0(j10 * ((long) this.f96406b), 1000000L, this.f96405a.f96396c);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        long jM90438o = C18643w0.m90438o((((long) this.f96405a.f96396c) * j10) / (((long) this.f96406b) * 1000000), 0L, this.f96408d - 1);
        long j11 = this.f96407c + (((long) this.f96405a.f96398e) * jM90438o);
        long jM92167a = m92167a(jM90438o);
        C15880k0 c15880k0 = new C15880k0(jM92167a, j11);
        if (jM92167a >= j10 || jM90438o == this.f96408d - 1) {
            return new InterfaceC15878j0.a(c15880k0);
        }
        long j12 = jM90438o + 1;
        return new InterfaceC15878j0.a(c15880k0, new C15880k0(m92167a(j12), this.f96407c + (((long) this.f96405a.f96398e) * j12)));
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return true;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f96409e;
    }
}
