package p679vb;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.j0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19303j0 implements InterfaceC19296g {

    /* JADX INFO: renamed from: b */
    public int f97544b;

    /* JADX INFO: renamed from: c */
    public float f97545c = 1.0f;

    /* JADX INFO: renamed from: d */
    public float f97546d = 1.0f;

    /* JADX INFO: renamed from: e */
    public InterfaceC19296g.a f97547e;

    /* JADX INFO: renamed from: f */
    public InterfaceC19296g.a f97548f;

    /* JADX INFO: renamed from: g */
    public InterfaceC19296g.a f97549g;

    /* JADX INFO: renamed from: h */
    public InterfaceC19296g.a f97550h;

    /* JADX INFO: renamed from: i */
    public boolean f97551i;

    /* JADX INFO: renamed from: j */
    public C19301i0 f97552j;

    /* JADX INFO: renamed from: k */
    public ByteBuffer f97553k;

    /* JADX INFO: renamed from: l */
    public ShortBuffer f97554l;

    /* JADX INFO: renamed from: m */
    public ByteBuffer f97555m;

    /* JADX INFO: renamed from: n */
    public long f97556n;

    /* JADX INFO: renamed from: o */
    public long f97557o;

    /* JADX INFO: renamed from: p */
    public boolean f97558p;

    public C19303j0() {
        InterfaceC19296g.a aVar = InterfaceC19296g.a.f97497e;
        this.f97547e = aVar;
        this.f97548f = aVar;
        this.f97549g = aVar;
        this.f97550h = aVar;
        ByteBuffer byteBuffer = InterfaceC19296g.f97496a;
        this.f97553k = byteBuffer;
        this.f97554l = byteBuffer.asShortBuffer();
        this.f97555m = byteBuffer;
        this.f97544b = -1;
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: a */
    public boolean mo93236a() {
        if (!this.f97558p) {
            return false;
        }
        C19301i0 c19301i0 = this.f97552j;
        return c19301i0 == null || c19301i0.m93265k() == 0;
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo93237b() {
        int iM93265k;
        C19301i0 c19301i0 = this.f97552j;
        if (c19301i0 != null && (iM93265k = c19301i0.m93265k()) > 0) {
            if (this.f97553k.capacity() < iM93265k) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM93265k).order(ByteOrder.nativeOrder());
                this.f97553k = byteBufferOrder;
                this.f97554l = byteBufferOrder.asShortBuffer();
            } else {
                this.f97553k.clear();
                this.f97554l.clear();
            }
            c19301i0.m93264j(this.f97554l);
            this.f97557o += (long) iM93265k;
            this.f97553k.limit(iM93265k);
            this.f97555m = this.f97553k;
        }
        ByteBuffer byteBuffer = this.f97555m;
        this.f97555m = InterfaceC19296g.f97496a;
        return byteBuffer;
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: c */
    public void mo93181c(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C19301i0 c19301i0 = (C19301i0) C15678a.m80393e(this.f97552j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f97556n += (long) iRemaining;
            c19301i0.m93273t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: d */
    public void mo93238d() {
        C19301i0 c19301i0 = this.f97552j;
        if (c19301i0 != null) {
            c19301i0.m93272s();
        }
        this.f97558p = true;
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: e */
    public InterfaceC19296g.a mo93239e(InterfaceC19296g.a aVar) throws InterfaceC19296g.b {
        if (aVar.f97500c != 2) {
            throw new InterfaceC19296g.b(aVar);
        }
        int i10 = this.f97544b;
        if (i10 == -1) {
            i10 = aVar.f97498a;
        }
        this.f97547e = aVar;
        InterfaceC19296g.a aVar2 = new InterfaceC19296g.a(i10, aVar.f97499b, 2);
        this.f97548f = aVar2;
        this.f97551i = true;
        return aVar2;
    }

    /* JADX INFO: renamed from: f */
    public long m93277f(long j10) {
        if (this.f97557o < 1024) {
            return (long) (((double) this.f97545c) * j10);
        }
        long jM93266l = this.f97556n - ((long) ((C19301i0) C15678a.m80393e(this.f97552j)).m93266l());
        int i10 = this.f97550h.f97498a;
        int i11 = this.f97549g.f97498a;
        long j11 = this.f97557o;
        return i10 == i11 ? C15703m0.m80582D0(j10, jM93266l, j11) : C15703m0.m80582D0(j10, jM93266l * ((long) i10), j11 * ((long) i11));
    }

    @Override // p679vb.InterfaceC19296g
    public void flush() {
        if (isActive()) {
            InterfaceC19296g.a aVar = this.f97547e;
            this.f97549g = aVar;
            InterfaceC19296g.a aVar2 = this.f97548f;
            this.f97550h = aVar2;
            if (this.f97551i) {
                this.f97552j = new C19301i0(aVar.f97498a, aVar.f97499b, this.f97545c, this.f97546d, aVar2.f97498a);
            } else {
                C19301i0 c19301i0 = this.f97552j;
                if (c19301i0 != null) {
                    c19301i0.m93263i();
                }
            }
        }
        this.f97555m = InterfaceC19296g.f97496a;
        this.f97556n = 0L;
        this.f97557o = 0L;
        this.f97558p = false;
    }

    /* JADX INFO: renamed from: g */
    public void m93278g(float f10) {
        if (this.f97546d != f10) {
            this.f97546d = f10;
            this.f97551i = true;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m93279h(float f10) {
        if (this.f97545c != f10) {
            this.f97545c = f10;
            this.f97551i = true;
        }
    }

    @Override // p679vb.InterfaceC19296g
    public boolean isActive() {
        if (this.f97548f.f97498a != -1) {
            return Math.abs(this.f97545c - 1.0f) >= 1.0E-4f || Math.abs(this.f97546d - 1.0f) >= 1.0E-4f || this.f97548f.f97498a != this.f97547e.f97498a;
        }
        return false;
    }

    @Override // p679vb.InterfaceC19296g
    public void reset() {
        this.f97545c = 1.0f;
        this.f97546d = 1.0f;
        InterfaceC19296g.a aVar = InterfaceC19296g.a.f97497e;
        this.f97547e = aVar;
        this.f97548f = aVar;
        this.f97549g = aVar;
        this.f97550h = aVar;
        ByteBuffer byteBuffer = InterfaceC19296g.f97496a;
        this.f97553k = byteBuffer;
        this.f97554l = byteBuffer.asShortBuffer();
        this.f97555m = byteBuffer;
        this.f97544b = -1;
        this.f97551i = false;
        this.f97552j = null;
        this.f97556n = 0L;
        this.f97557o = 0L;
        this.f97558p = false;
    }
}
