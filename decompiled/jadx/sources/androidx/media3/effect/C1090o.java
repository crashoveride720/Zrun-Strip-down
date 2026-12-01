package androidx.media3.effect;

import androidx.media3.common.C1072a;
import androidx.media3.effect.C1090o;
import java.util.Objects;
import p567q2.C17581q0;
import p567q2.C17582r;
import p567q2.C17586t;
import p567q2.InterfaceC17551b0;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;
import p631t2.C18632r;
import p718x2.C19874l;

/* JADX INFO: renamed from: androidx.media3.effect.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1090o extends AbstractC1091p {

    /* JADX INFO: renamed from: d */
    public C1083h f5006d;

    /* JADX INFO: renamed from: e */
    public InterfaceC17551b0 f5007e;

    /* JADX INFO: renamed from: f */
    public C17582r f5008f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC17584s f5009g;

    public C1090o(InterfaceC17584s interfaceC17584s, C1093r c1093r) {
        super(c1093r);
        this.f5009g = interfaceC17584s;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m5750s(C1090o c1090o) {
        ((C1083h) C18598a.m90016e(c1090o.f5006d)).m5685h();
        C19874l.m94509e("TexIdTextureManager", "SignalEOS", Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m5751t(C1090o c1090o, int i10, C17582r c17582r, long j10) {
        c1090o.getClass();
        C1072a c1072a = c17582r.f89704a;
        ((C1083h) C18598a.m90016e(c1090o.f5006d)).m5684g(new C17586t(i10, -1, -1, c1072a.f4711v, c1072a.f4712w), j10);
        C19874l.m94510f("VideoFrameProcessor", "QueueTexture", j10, "%dx%d", Integer.valueOf(c17582r.f89704a.f4711v), Integer.valueOf(c17582r.f89704a.f4712w));
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: a */
    public void mo5604a(final C17586t c17586t) {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.v2
            @Override // androidx.media3.effect.C1093r.b
            public final void run() throws C17581q0 {
                ((InterfaceC17551b0) C18598a.m90016e(this.f98815a.f5007e)).mo85637a(c17586t.f89708a, C18632r.m90306p());
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: d */
    public synchronized void mo5591d() throws C17581q0 {
        ((C1083h) C18598a.m90016e(this.f5006d)).mo5605b();
        super.mo5591d();
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: e */
    public void mo5592e() {
        C18598a.m90016e(this.f5006d);
        C1093r c1093r = this.f5010a;
        final C1083h c1083h = this.f5006d;
        Objects.requireNonNull(c1083h);
        c1093r.m5764j(new C1093r.b() { // from class: x2.w2
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                c1083h.mo5592e();
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: g */
    public int mo5593g() {
        return ((C1083h) C18598a.m90016e(this.f5006d)).m5683f();
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: i */
    public void mo5752i(final int i10, final long j10) {
        final C17582r c17582r = (C17582r) C18598a.m90016e(this.f5008f);
        C18598a.m90016e(this.f5007e);
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.t2
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1090o.m5751t(this.f98804a, i10, c17582r, j10);
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: k */
    public void mo5595k() {
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: m */
    public void mo5657m(C17582r c17582r, boolean z10) {
        this.f5008f = c17582r;
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: o */
    public void mo5753o(InterfaceC17551b0 interfaceC17551b0) {
        this.f5007e = interfaceC17551b0;
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: p */
    public void mo5596p(InterfaceC1084i interfaceC1084i) {
        this.f5006d = new C1083h(this.f5009g, interfaceC1084i, this.f5010a);
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: q */
    public void mo5597q() {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.u2
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1090o.m5750s(this.f98811a);
            }
        });
    }
}
