package p321f3;

import java.io.IOException;
import p359h3.InterfaceC14142y;
import p384i3.InterfaceC14464b;
import p631t2.C18598a;
import p631t2.C18643w0;
import p745y2.C20397c4;
import p745y2.C20522y2;

/* JADX INFO: renamed from: f3.y */
/* JADX INFO: loaded from: classes.dex */
public final class C13558y implements InterfaceC13502b0, InterfaceC13502b0.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13505c0.b f75930a;

    /* JADX INFO: renamed from: b */
    public final long f75931b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14464b f75932c;

    /* JADX INFO: renamed from: d */
    public InterfaceC13505c0 f75933d;

    /* JADX INFO: renamed from: e */
    public InterfaceC13502b0 f75934e;

    /* JADX INFO: renamed from: f */
    public InterfaceC13502b0.a f75935f;

    /* JADX INFO: renamed from: g */
    public a f75936g;

    /* JADX INFO: renamed from: h */
    public boolean f75937h;

    /* JADX INFO: renamed from: i */
    public long f75938i = -9223372036854775807L;

    /* JADX INFO: renamed from: f3.y$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m72564a(InterfaceC13505c0.b bVar, IOException iOException);

        /* JADX INFO: renamed from: b */
        void m72565b(InterfaceC13505c0.b bVar);
    }

    public C13558y(InterfaceC13505c0.b bVar, InterfaceC14464b interfaceC14464b, long j10) {
        this.f75930a = bVar;
        this.f75932c = interfaceC14464b;
        this.f75931b = j10;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: a */
    public long mo72251a() {
        return ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72251a();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: b */
    public boolean mo72252b() {
        InterfaceC13502b0 interfaceC13502b0 = this.f75934e;
        return interfaceC13502b0 != null && interfaceC13502b0.mo72252b();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: c */
    public long mo72253c() {
        return ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72253c();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: d */
    public void mo72254d(long j10) {
        ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72254d(j10);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: e */
    public long mo72257e(long j10) {
        return ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72257e(j10);
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: f */
    public boolean mo72255f(C20522y2 c20522y2) {
        InterfaceC13502b0 interfaceC13502b0 = this.f75934e;
        return interfaceC13502b0 != null && interfaceC13502b0.mo72255f(c20522y2);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: g */
    public long mo72258g() {
        return ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72258g();
    }

    @Override // p321f3.InterfaceC13502b0.a
    /* JADX INFO: renamed from: h */
    public void mo72265h(InterfaceC13502b0 interfaceC13502b0) {
        ((InterfaceC13502b0.a) C18643w0.m90423h(this.f75935f)).mo72265h(this);
        a aVar = this.f75936g;
        if (aVar != null) {
            aVar.m72565b(this.f75930a);
        }
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: i */
    public void mo72259i() throws IOException {
        try {
            InterfaceC13502b0 interfaceC13502b0 = this.f75934e;
            if (interfaceC13502b0 != null) {
                interfaceC13502b0.mo72259i();
                return;
            }
            InterfaceC13505c0 interfaceC13505c0 = this.f75933d;
            if (interfaceC13505c0 != null) {
                interfaceC13505c0.mo72281b();
            }
        } catch (IOException e10) {
            a aVar = this.f75936g;
            if (aVar == null) {
                throw e10;
            }
            if (this.f75937h) {
                return;
            }
            this.f75937h = true;
            aVar.m72564a(this.f75930a, e10);
        }
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: k */
    public C13527j1 mo72260k() {
        return ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72260k();
    }

    /* JADX INFO: renamed from: l */
    public void m72556l(InterfaceC13505c0.b bVar) {
        long jM72559r = m72559r(this.f75931b);
        InterfaceC13502b0 interfaceC13502b0Mo72285k = ((InterfaceC13505c0) C18598a.m90016e(this.f75933d)).mo72285k(bVar, this.f75932c, jM72559r);
        this.f75934e = interfaceC13502b0Mo72285k;
        if (this.f75935f != null) {
            interfaceC13502b0Mo72285k.mo72264v(this, jM72559r);
        }
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: m */
    public void mo72261m(long j10, boolean z10) {
        ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72261m(j10, z10);
    }

    /* JADX INFO: renamed from: n */
    public long m72557n() {
        return this.f75938i;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: o */
    public long mo72262o(long j10, C20397c4 c20397c4) {
        return ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72262o(j10, c20397c4);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: p */
    public long mo72263p(InterfaceC14142y[] interfaceC14142yArr, boolean[] zArr, InterfaceC13561z0[] interfaceC13561z0Arr, boolean[] zArr2, long j10) {
        long j11 = this.f75938i;
        long j12 = (j11 == -9223372036854775807L || j10 != this.f75931b) ? j10 : j11;
        this.f75938i = -9223372036854775807L;
        return ((InterfaceC13502b0) C18643w0.m90423h(this.f75934e)).mo72263p(interfaceC14142yArr, zArr, interfaceC13561z0Arr, zArr2, j12);
    }

    /* JADX INFO: renamed from: q */
    public long m72558q() {
        return this.f75931b;
    }

    /* JADX INFO: renamed from: r */
    public final long m72559r(long j10) {
        long j11 = this.f75938i;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // p321f3.InterfaceC13500a1.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo72256j(InterfaceC13502b0 interfaceC13502b0) {
        ((InterfaceC13502b0.a) C18643w0.m90423h(this.f75935f)).mo72256j(this);
    }

    /* JADX INFO: renamed from: t */
    public void m72561t(long j10) {
        this.f75938i = j10;
    }

    /* JADX INFO: renamed from: u */
    public void m72562u() {
        if (this.f75934e != null) {
            ((InterfaceC13505c0) C18598a.m90016e(this.f75933d)).mo72284f(this.f75934e);
        }
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: v */
    public void mo72264v(InterfaceC13502b0.a aVar, long j10) {
        this.f75935f = aVar;
        InterfaceC13502b0 interfaceC13502b0 = this.f75934e;
        if (interfaceC13502b0 != null) {
            interfaceC13502b0.mo72264v(this, m72559r(this.f75931b));
        }
    }

    /* JADX INFO: renamed from: w */
    public void m72563w(InterfaceC13505c0 interfaceC13505c0) {
        C18598a.m90018g(this.f75933d == null);
        this.f75933d = interfaceC13505c0;
    }
}
