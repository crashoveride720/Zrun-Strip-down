package p745y2;

import p321f3.C13527j1;
import p321f3.InterfaceC13505c0;
import p359h3.InterfaceC14142y;
import p384i3.InterfaceC14464b;
import p567q2.AbstractC17569k0;
import p631t2.C18642w;
import p771z2.C20942a4;

/* JADX INFO: renamed from: y2.x2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20517x2 {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public static final InterfaceC13505c0.b f101105a = new InterfaceC13505c0.b(new Object());

    /* JADX INFO: renamed from: y2.x2$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C20942a4 f101106a;

        /* JADX INFO: renamed from: b */
        public final AbstractC17569k0 f101107b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC13505c0.b f101108c;

        /* JADX INFO: renamed from: d */
        public final long f101109d;

        /* JADX INFO: renamed from: e */
        public final long f101110e;

        /* JADX INFO: renamed from: f */
        public final float f101111f;

        /* JADX INFO: renamed from: g */
        public final boolean f101112g;

        /* JADX INFO: renamed from: h */
        public final boolean f101113h;

        /* JADX INFO: renamed from: i */
        public final long f101114i;

        /* JADX INFO: renamed from: j */
        public final long f101115j;

        public a(C20942a4 c20942a4, AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar, long j10, long j11, float f10, boolean z10, boolean z11, long j12, long j13) {
            this.f101106a = c20942a4;
            this.f101107b = abstractC17569k0;
            this.f101108c = bVar;
            this.f101109d = j10;
            this.f101110e = j11;
            this.f101111f = f10;
            this.f101112g = z10;
            this.f101113h = z11;
            this.f101114i = j12;
            this.f101115j = j13;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    default boolean m96820a() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    default long m96821b() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    default void m96822c() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    default boolean m96823d(long j10, float f10, boolean z10, long j11) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    /* JADX INFO: renamed from: e */
    InterfaceC14464b mo96484e();

    @Deprecated
    /* JADX INFO: renamed from: f */
    default void m96824f() {
        throw new IllegalStateException("onStopped not implemented");
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    default void m96825g() {
        throw new IllegalStateException("onReleased not implemented");
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    default boolean m96826h(long j10, long j11, float f10) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    /* JADX INFO: renamed from: i */
    default void mo96485i(C20942a4 c20942a4) {
        m96824f();
    }

    /* JADX INFO: renamed from: j */
    default void mo96486j(C20942a4 c20942a4) {
        m96825g();
    }

    /* JADX INFO: renamed from: k */
    default boolean mo96487k(a aVar) {
        return m96826h(aVar.f101109d, aVar.f101110e, aVar.f101111f);
    }

    /* JADX INFO: renamed from: l */
    default boolean mo96488l(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar, long j10) {
        C18642w.m90344i("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    /* JADX INFO: renamed from: m */
    default void mo96489m(a aVar, C13527j1 c13527j1, InterfaceC14142y[] interfaceC14142yArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    /* JADX INFO: renamed from: n */
    default boolean mo96490n(C20942a4 c20942a4) {
        return m96820a();
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    default boolean m96827o(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar, long j10, float f10, boolean z10, long j11) {
        return m96823d(j10, f10, z10, j11);
    }

    /* JADX INFO: renamed from: p */
    default long mo96491p(C20942a4 c20942a4) {
        return m96821b();
    }

    /* JADX INFO: renamed from: q */
    default boolean mo96492q(a aVar) {
        return m96827o(aVar.f101107b, aVar.f101108c, aVar.f101110e, aVar.f101111f, aVar.f101113h, aVar.f101114i);
    }

    /* JADX INFO: renamed from: r */
    default void mo96493r(C20942a4 c20942a4) {
        m96822c();
    }
}
