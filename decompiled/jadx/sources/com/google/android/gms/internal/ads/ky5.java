package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface ky5 {
    /* JADX INFO: renamed from: D */
    default AbstractC9653xv mo52075D() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    void mo46743a(gy5 gy5Var);

    /* JADX INFO: renamed from: b */
    void mo50949b(jy5 jy5Var);

    /* JADX INFO: renamed from: c */
    void mo50950c(Handler handler, uy5 uy5Var);

    /* JADX INFO: renamed from: d */
    default boolean mo52076d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    default void mo50951e(jy5 jy5Var, oq5 oq5Var, InterfaceC8914e1 interfaceC8914e1) {
        interfaceC8914e1.mo48471i();
        throw new IllegalStateException("prepareSource(MediaSourceCaller, TransferListener, PlayerId) not implemented");
    }

    /* JADX INFO: renamed from: f */
    void mo50952f(jy5 jy5Var);

    /* JADX INFO: renamed from: h */
    void mo50953h(jy5 jy5Var);

    /* JADX INFO: renamed from: i */
    void mo50954i(uy5 uy5Var);

    /* JADX INFO: renamed from: j */
    default void mo46744j(C9332p9 c9332p9) {
    }

    /* JADX INFO: renamed from: k */
    void mo50955k(ev5 ev5Var);

    /* JADX INFO: renamed from: l */
    gy5 mo46745l(iy5 iy5Var, InterfaceC9659y0 interfaceC9659y0, long j10);

    /* JADX INFO: renamed from: m */
    void mo46746m() throws IOException;

    /* JADX INFO: renamed from: n */
    void mo50956n(Handler handler, ev5 ev5Var);

    /* JADX INFO: renamed from: r */
    C9332p9 mo46748r();
}
