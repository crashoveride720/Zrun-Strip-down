package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public interface fm5 {
    /* JADX INFO: renamed from: a */
    default void mo49377a(oq5 oq5Var) {
        throw new IllegalStateException("onPrepared not implemented");
    }

    /* JADX INFO: renamed from: b */
    default long mo49378b(oq5 oq5Var) {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    /* JADX INFO: renamed from: c */
    InterfaceC9659y0 mo49379c(oq5 oq5Var);

    /* JADX INFO: renamed from: d */
    default void mo49380d(em5 em5Var, n06 n06Var, InterfaceC9248n0[] interfaceC9248n0Arr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    /* JADX INFO: renamed from: e */
    default boolean mo49381e(oq5 oq5Var) {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    /* JADX INFO: renamed from: f */
    default void mo49382f(oq5 oq5Var) {
        throw new IllegalStateException("onReleased not implemented");
    }

    /* JADX INFO: renamed from: g */
    default boolean mo49383g(oq5 oq5Var, AbstractC9653xv abstractC9653xv, iy5 iy5Var, long j10) {
        t82.m56035c("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    /* JADX INFO: renamed from: h */
    default void mo49384h(oq5 oq5Var) {
        throw new IllegalStateException("onStopped not implemented");
    }

    /* JADX INFO: renamed from: i */
    default boolean mo49385i(em5 em5Var) {
        AbstractC9653xv abstractC9653xv = em5Var.f47028b;
        throw null;
    }

    /* JADX INFO: renamed from: j */
    default boolean mo49386j(em5 em5Var) {
        long j10 = em5Var.f47030d;
        throw null;
    }
}
