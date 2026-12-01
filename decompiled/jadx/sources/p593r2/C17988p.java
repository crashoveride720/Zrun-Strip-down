package p593r2;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: r2.p */
/* JADX INFO: loaded from: classes.dex */
public class C17988p implements InterfaceC17979g {

    /* JADX INFO: renamed from: b */
    public final Object f92337b;

    /* JADX INFO: renamed from: c */
    public final C17985m f92338c;

    public C17988p(Object obj, boolean z10) {
        this.f92337b = obj;
        this.f92338c = new C17985m(z10);
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: a */
    public final boolean mo383a() {
        boolean zMo383a;
        synchronized (this.f92337b) {
            zMo383a = this.f92338c.mo383a();
        }
        return zMo383a;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo384b() {
        ByteBuffer byteBufferMo384b;
        synchronized (this.f92337b) {
            byteBufferMo384b = this.f92338c.mo384b();
        }
        return byteBufferMo384b;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public final void mo330c(ByteBuffer byteBuffer) {
        synchronized (this.f92337b) {
            this.f92338c.mo330c(byteBuffer);
        }
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: d */
    public final void mo87665d() {
        synchronized (this.f92337b) {
            this.f92338c.mo87665d();
        }
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: e */
    public long mo385e(long j10) {
        return m87722g(j10);
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: f */
    public final InterfaceC17979g.a mo87666f(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        InterfaceC17979g.a aVarMo87666f;
        synchronized (this.f92337b) {
            aVarMo87666f = this.f92338c.mo87666f(aVar);
        }
        return aVarMo87666f;
    }

    @Override // p593r2.InterfaceC17979g
    public final void flush() {
        synchronized (this.f92337b) {
            this.f92338c.flush();
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m87722g(long j10) {
        long jM87711i;
        synchronized (this.f92337b) {
            jM87711i = this.f92338c.m87711i(j10);
        }
        return jM87711i;
    }

    /* JADX INFO: renamed from: h */
    public final void m87723h(float f10) {
        synchronized (this.f92337b) {
            this.f92338c.m87713k(f10);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m87724i(float f10) {
        synchronized (this.f92337b) {
            this.f92338c.m87714l(f10);
        }
    }

    @Override // p593r2.InterfaceC17979g
    public final boolean isActive() {
        boolean zIsActive;
        synchronized (this.f92337b) {
            zIsActive = this.f92338c.isActive();
        }
        return zIsActive;
    }

    @Override // p593r2.InterfaceC17979g
    public final void reset() {
        synchronized (this.f92337b) {
            this.f92338c.reset();
        }
    }
}
