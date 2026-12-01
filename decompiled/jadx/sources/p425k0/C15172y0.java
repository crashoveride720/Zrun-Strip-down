package p425k0;

import java.util.Objects;
import java.util.concurrent.Executor;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;
import p630t1.InterfaceC18587a;
import p742y.AbstractC20324n;
import p742y.C20308i2;
import p742y.C20335q1;
import p742y.InterfaceC20356x1;
import p742y.InterfaceC20359y1;

/* JADX INFO: renamed from: k0.y0 */
/* JADX INFO: loaded from: classes.dex */
public class C15172y0 implements InterfaceC15158r0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20359y1 f81934a;

    /* JADX INFO: renamed from: b */
    public final Executor f81935b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18587a<Throwable> f81936c;

    public C15172y0(AbstractC20324n abstractC20324n) {
        InterfaceC20359y1 interfaceC20359y1M95917f = abstractC20324n.m95917f();
        Objects.requireNonNull(interfaceC20359y1M95917f);
        this.f81934a = interfaceC20359y1M95917f;
        this.f81935b = abstractC20324n.m95914c();
        this.f81936c = abstractC20324n.m95913b();
    }

    @Override // p425k0.InterfaceC15158r0
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC16850n<Void> mo78258a(int i10, int i11) {
        return C13238n.m71007n(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // p742y.InterfaceC20359y1
    /* JADX INFO: renamed from: b */
    public void mo78272b(final C20308i2 c20308i2) {
        this.f81935b.execute(new Runnable() { // from class: k0.w0
            @Override // java.lang.Runnable
            public final void run() throws C20335q1 {
                this.f81925a.f81934a.mo78272b(c20308i2);
            }
        });
    }

    @Override // p742y.InterfaceC20359y1
    /* JADX INFO: renamed from: c */
    public void mo78273c(final InterfaceC20356x1 interfaceC20356x1) {
        this.f81935b.execute(new Runnable() { // from class: k0.x0
            @Override // java.lang.Runnable
            public final void run() throws C20335q1 {
                this.f81929a.f81934a.mo78273c(interfaceC20356x1);
            }
        });
    }

    @Override // p425k0.InterfaceC15158r0
    public void release() {
    }
}
