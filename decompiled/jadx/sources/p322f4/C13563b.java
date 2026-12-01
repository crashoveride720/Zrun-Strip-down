package p322f4;

import java.math.RoundingMode;
import p472m3.C15868e0;
import p472m3.InterfaceC15878j0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: f4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13563b implements InterfaceC13568g {

    /* JADX INFO: renamed from: a */
    public final long f75994a;

    /* JADX INFO: renamed from: b */
    public final long f75995b;

    /* JADX INFO: renamed from: c */
    public final int f75996c;

    /* JADX INFO: renamed from: d */
    public final C15868e0 f75997d;

    public C13563b(long j10, long j11, long j12) {
        this.f75997d = new C15868e0(new long[]{j11}, new long[]{0}, j10);
        this.f75994a = j11;
        this.f75995b = j12;
        int i10 = -2147483647;
        if (j10 == -9223372036854775807L) {
            this.f75996c = -2147483647;
            return;
        }
        long jM90397X0 = C18643w0.m90397X0(j11 - j12, 8L, j10, RoundingMode.HALF_UP);
        if (jM90397X0 > 0 && jM90397X0 <= 2147483647L) {
            i10 = (int) jM90397X0;
        }
        this.f75996c = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m72627a(long j10) {
        return this.f75997d.m81180g(j10, 100000L);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        return this.f75997d.mo72628b(j10);
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: c */
    public long mo72622c() {
        return this.f75995b;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return this.f75997d.mo72629d();
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: e */
    public long mo72623e(long j10) {
        return this.f75997d.m81179e(j10);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f75997d.mo72506f();
    }

    /* JADX INFO: renamed from: g */
    public void m72630g(long j10, long j11) {
        if (m72627a(j10)) {
            return;
        }
        this.f75997d.m81178a(j10, j11);
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: h */
    public long mo72624h() {
        return this.f75994a;
    }

    /* JADX INFO: renamed from: i */
    public void m72631i(long j10) {
        this.f75997d.m81181i(j10);
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: m */
    public int mo72626m() {
        return this.f75996c;
    }
}
