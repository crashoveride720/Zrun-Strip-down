package androidx.media3.effect;

import java.util.concurrent.Executor;
import p567q2.C17581q0;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;

/* JADX INFO: renamed from: androidx.media3.effect.i */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1084i {

    /* JADX INFO: renamed from: androidx.media3.effect.i$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo5686b(C17581q0 c17581q0);
    }

    /* JADX INFO: renamed from: androidx.media3.effect.i$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        default void mo5604a(C17586t c17586t) {
        }

        /* JADX INFO: renamed from: b */
        default void mo5605b() {
        }

        /* JADX INFO: renamed from: e */
        default void mo5592e() {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.i$c */
    public interface c {
        /* JADX INFO: renamed from: c */
        default void mo5606c() {
        }

        /* JADX INFO: renamed from: d */
        default void mo5607d(C17586t c17586t, long j10) {
        }
    }

    void flush();

    /* JADX INFO: renamed from: g */
    void mo5578g();

    /* JADX INFO: renamed from: h */
    void mo5579h(C17586t c17586t);

    /* JADX INFO: renamed from: i */
    void mo5580i(Executor executor, a aVar);

    /* JADX INFO: renamed from: j */
    void mo5581j(InterfaceC17584s interfaceC17584s, C17586t c17586t, long j10);

    /* JADX INFO: renamed from: l */
    void mo5583l(c cVar);

    /* JADX INFO: renamed from: n */
    void mo5585n(b bVar);

    void release() throws C17581q0;
}
