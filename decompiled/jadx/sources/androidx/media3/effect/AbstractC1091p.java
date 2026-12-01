package androidx.media3.effect;

import android.graphics.Bitmap;
import android.view.Surface;
import p567q2.C17581q0;
import p567q2.C17582r;
import p567q2.InterfaceC17551b0;
import p631t2.InterfaceC18631q0;

/* JADX INFO: renamed from: androidx.media3.effect.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1091p implements InterfaceC1084i.b {

    /* JADX INFO: renamed from: a */
    public final C1093r f5010a;

    /* JADX INFO: renamed from: b */
    public final Object f5011b = new Object();

    /* JADX INFO: renamed from: c */
    public C1093r.b f5012c;

    public AbstractC1091p(C1093r c1093r) {
        this.f5010a = c1093r;
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: b */
    public final void mo5605b() {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.x2
            @Override // androidx.media3.effect.C1093r.b
            public final void run() throws C17581q0 {
                this.f98822a.mo5591d();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void mo5653c() {
    }

    /* JADX INFO: renamed from: d */
    public void mo5591d() throws C17581q0 {
        synchronized (this.f5011b) {
            try {
                C1093r.b bVar = this.f5012c;
                if (bVar != null) {
                    this.f5010a.m5766l(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public Surface mo5654f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo5593g();

    /* JADX INFO: renamed from: h */
    public void mo5594h(Bitmap bitmap, C17582r c17582r, InterfaceC18631q0 interfaceC18631q0) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: i */
    public void mo5752i(int i10, long j10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    public void mo5655j(C17582r c17582r) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo5595k() throws C17581q0;

    /* JADX INFO: renamed from: l */
    public void mo5656l() {
    }

    /* JADX INFO: renamed from: m */
    public void mo5657m(C17582r c17582r, boolean z10) {
    }

    /* JADX INFO: renamed from: n */
    public final void m5754n(C1093r.b bVar) {
        synchronized (this.f5011b) {
            this.f5012c = bVar;
        }
    }

    /* JADX INFO: renamed from: o */
    public void mo5753o(InterfaceC17551b0 interfaceC17551b0) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo5596p(InterfaceC1084i interfaceC1084i);

    /* JADX INFO: renamed from: q */
    public abstract void mo5597q();
}
