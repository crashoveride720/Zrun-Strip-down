package p593r2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: r2.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC17981i implements InterfaceC17979g {

    /* JADX INFO: renamed from: b */
    public InterfaceC17979g.a f92272b;

    /* JADX INFO: renamed from: c */
    public InterfaceC17979g.a f92273c;

    /* JADX INFO: renamed from: d */
    public InterfaceC17979g.a f92274d;

    /* JADX INFO: renamed from: e */
    public InterfaceC17979g.a f92275e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f92276f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f92277g;

    /* JADX INFO: renamed from: h */
    public boolean f92278h;

    public AbstractC17981i() {
        ByteBuffer byteBuffer = InterfaceC17979g.f92265a;
        this.f92276f = byteBuffer;
        this.f92277g = byteBuffer;
        InterfaceC17979g.a aVar = InterfaceC17979g.a.f92266e;
        this.f92274d = aVar;
        this.f92275e = aVar;
        this.f92272b = aVar;
        this.f92273c = aVar;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: a */
    public boolean mo383a() {
        return this.f92278h && this.f92277g == InterfaceC17979g.f92265a;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo384b() {
        ByteBuffer byteBuffer = this.f92277g;
        this.f92277g = InterfaceC17979g.f92265a;
        return byteBuffer;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: d */
    public final void mo87665d() {
        this.f92278h = true;
        mo341j();
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: f */
    public final InterfaceC17979g.a mo87666f(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        this.f92274d = aVar;
        this.f92275e = mo331h(aVar);
        return isActive() ? this.f92275e : InterfaceC17979g.a.f92266e;
    }

    @Override // p593r2.InterfaceC17979g
    public final void flush() {
        this.f92277g = InterfaceC17979g.f92265a;
        this.f92278h = false;
        this.f92272b = this.f92274d;
        this.f92273c = this.f92275e;
        mo332i();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m87667g() {
        return this.f92277g.hasRemaining();
    }

    /* JADX INFO: renamed from: h */
    public abstract InterfaceC17979g.a mo331h(InterfaceC17979g.a aVar) throws InterfaceC17979g.b;

    /* JADX INFO: renamed from: i */
    public void mo332i() {
    }

    @Override // p593r2.InterfaceC17979g
    public boolean isActive() {
        return this.f92275e != InterfaceC17979g.a.f92266e;
    }

    /* JADX INFO: renamed from: j */
    public void mo341j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo333k() {
    }

    /* JADX INFO: renamed from: l */
    public final ByteBuffer m87668l(int i10) {
        if (this.f92276f.capacity() < i10) {
            this.f92276f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f92276f.clear();
        }
        ByteBuffer byteBuffer = this.f92276f;
        this.f92277g = byteBuffer;
        return byteBuffer;
    }

    @Override // p593r2.InterfaceC17979g
    public final void reset() {
        ByteBuffer byteBuffer = InterfaceC17979g.f92265a;
        this.f92277g = byteBuffer;
        this.f92278h = false;
        this.f92276f = byteBuffer;
        InterfaceC17979g.a aVar = InterfaceC17979g.a.f92266e;
        this.f92274d = aVar;
        this.f92275e = aVar;
        this.f92272b = aVar;
        this.f92273c = aVar;
        mo333k();
    }
}
