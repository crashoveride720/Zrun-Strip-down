package p679vb;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: vb.w */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19318w implements InterfaceC19296g {

    /* JADX INFO: renamed from: b */
    public InterfaceC19296g.a f97639b;

    /* JADX INFO: renamed from: c */
    public InterfaceC19296g.a f97640c;

    /* JADX INFO: renamed from: d */
    public InterfaceC19296g.a f97641d;

    /* JADX INFO: renamed from: e */
    public InterfaceC19296g.a f97642e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f97643f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f97644g;

    /* JADX INFO: renamed from: h */
    public boolean f97645h;

    public AbstractC19318w() {
        ByteBuffer byteBuffer = InterfaceC19296g.f97496a;
        this.f97643f = byteBuffer;
        this.f97644g = byteBuffer;
        InterfaceC19296g.a aVar = InterfaceC19296g.a.f97497e;
        this.f97641d = aVar;
        this.f97642e = aVar;
        this.f97639b = aVar;
        this.f97640c = aVar;
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: a */
    public boolean mo93236a() {
        return this.f97645h && this.f97644g == InterfaceC19296g.f97496a;
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo93237b() {
        ByteBuffer byteBuffer = this.f97644g;
        this.f97644g = InterfaceC19296g.f97496a;
        return byteBuffer;
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: d */
    public final void mo93238d() {
        this.f97645h = true;
        mo93241i();
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: e */
    public final InterfaceC19296g.a mo93239e(InterfaceC19296g.a aVar) throws InterfaceC19296g.b {
        this.f97641d = aVar;
        this.f97642e = mo93182g(aVar);
        return isActive() ? this.f97642e : InterfaceC19296g.a.f97497e;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m93364f() {
        return this.f97644g.hasRemaining();
    }

    @Override // p679vb.InterfaceC19296g
    public final void flush() {
        this.f97644g = InterfaceC19296g.f97496a;
        this.f97645h = false;
        this.f97639b = this.f97641d;
        this.f97640c = this.f97642e;
        mo93240h();
    }

    /* JADX INFO: renamed from: g */
    public abstract InterfaceC19296g.a mo93182g(InterfaceC19296g.a aVar) throws InterfaceC19296g.b;

    /* JADX INFO: renamed from: h */
    public void mo93240h() {
    }

    /* JADX INFO: renamed from: i */
    public void mo93241i() {
    }

    @Override // p679vb.InterfaceC19296g
    public boolean isActive() {
        return this.f97642e != InterfaceC19296g.a.f97497e;
    }

    /* JADX INFO: renamed from: j */
    public void mo93242j() {
    }

    /* JADX INFO: renamed from: k */
    public final ByteBuffer m93365k(int i10) {
        if (this.f97643f.capacity() < i10) {
            this.f97643f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f97643f.clear();
        }
        ByteBuffer byteBuffer = this.f97643f;
        this.f97644g = byteBuffer;
        return byteBuffer;
    }

    @Override // p679vb.InterfaceC19296g
    public final void reset() {
        flush();
        this.f97643f = InterfaceC19296g.f97496a;
        InterfaceC19296g.a aVar = InterfaceC19296g.a.f97497e;
        this.f97641d = aVar;
        this.f97642e = aVar;
        this.f97639b = aVar;
        this.f97640c = aVar;
        mo93242j();
    }
}
