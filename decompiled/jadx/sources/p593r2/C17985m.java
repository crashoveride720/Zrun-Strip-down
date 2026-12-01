package p593r2;

import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: r2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C17985m implements InterfaceC17979g {

    /* JADX INFO: renamed from: b */
    public final boolean f92309b;

    /* JADX INFO: renamed from: c */
    public int f92310c;

    /* JADX INFO: renamed from: d */
    public float f92311d;

    /* JADX INFO: renamed from: e */
    public float f92312e;

    /* JADX INFO: renamed from: f */
    public InterfaceC17979g.a f92313f;

    /* JADX INFO: renamed from: g */
    public InterfaceC17979g.a f92314g;

    /* JADX INFO: renamed from: h */
    public InterfaceC17979g.a f92315h;

    /* JADX INFO: renamed from: i */
    public InterfaceC17979g.a f92316i;

    /* JADX INFO: renamed from: j */
    public boolean f92317j;

    /* JADX INFO: renamed from: k */
    public C17984l f92318k;

    /* JADX INFO: renamed from: l */
    public ByteBuffer f92319l;

    /* JADX INFO: renamed from: m */
    public ShortBuffer f92320m;

    /* JADX INFO: renamed from: n */
    public ByteBuffer f92321n;

    /* JADX INFO: renamed from: o */
    public long f92322o;

    /* JADX INFO: renamed from: p */
    public long f92323p;

    /* JADX INFO: renamed from: q */
    public boolean f92324q;

    public C17985m(boolean z10) {
        this.f92311d = 1.0f;
        this.f92312e = 1.0f;
        InterfaceC17979g.a aVar = InterfaceC17979g.a.f92266e;
        this.f92313f = aVar;
        this.f92314g = aVar;
        this.f92315h = aVar;
        this.f92316i = aVar;
        ByteBuffer byteBuffer = InterfaceC17979g.f92265a;
        this.f92319l = byteBuffer;
        this.f92320m = byteBuffer.asShortBuffer();
        this.f92321n = byteBuffer;
        this.f92310c = -1;
        this.f92309b = z10;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: a */
    public boolean mo383a() {
        if (!this.f92324q) {
            return false;
        }
        C17984l c17984l = this.f92318k;
        return c17984l == null || c17984l.m87697m() == 0;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo384b() {
        int iM87697m;
        C17984l c17984l = this.f92318k;
        if (c17984l != null && (iM87697m = c17984l.m87697m()) > 0) {
            if (this.f92319l.capacity() < iM87697m) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM87697m).order(ByteOrder.nativeOrder());
                this.f92319l = byteBufferOrder;
                this.f92320m = byteBufferOrder.asShortBuffer();
            } else {
                this.f92319l.clear();
                this.f92320m.clear();
            }
            c17984l.m87696l(this.f92320m);
            this.f92323p += (long) iM87697m;
            this.f92319l.limit(iM87697m);
            this.f92321n = this.f92319l;
        }
        ByteBuffer byteBuffer = this.f92321n;
        this.f92321n = InterfaceC17979g.f92265a;
        return byteBuffer;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public void mo330c(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C17984l c17984l = (C17984l) C18598a.m90016e(this.f92318k);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f92322o += (long) iRemaining;
            c17984l.m87705v(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: d */
    public void mo87665d() {
        C17984l c17984l = this.f92318k;
        if (c17984l != null) {
            c17984l.m87704u();
        }
        this.f92324q = true;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: e */
    public long mo385e(long j10) {
        return m87711i(j10);
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: f */
    public InterfaceC17979g.a mo87666f(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        if (aVar.f92269c != 2) {
            throw new InterfaceC17979g.b(aVar);
        }
        int i10 = this.f92310c;
        if (i10 == -1) {
            i10 = aVar.f92267a;
        }
        this.f92313f = aVar;
        InterfaceC17979g.a aVar2 = new InterfaceC17979g.a(i10, aVar.f92268b, 2);
        this.f92314g = aVar2;
        this.f92317j = true;
        return aVar2;
    }

    @Override // p593r2.InterfaceC17979g
    public void flush() {
        if (isActive()) {
            InterfaceC17979g.a aVar = this.f92313f;
            this.f92315h = aVar;
            InterfaceC17979g.a aVar2 = this.f92314g;
            this.f92316i = aVar2;
            if (this.f92317j) {
                this.f92318k = new C17984l(aVar.f92267a, aVar.f92268b, this.f92311d, this.f92312e, aVar2.f92267a);
            } else {
                C17984l c17984l = this.f92318k;
                if (c17984l != null) {
                    c17984l.m87695j();
                }
            }
        }
        this.f92321n = InterfaceC17979g.f92265a;
        this.f92322o = 0L;
        this.f92323p = 0L;
        this.f92324q = false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m87709g() {
        return Math.abs(this.f92311d - 1.0f) < 1.0E-4f && Math.abs(this.f92312e - 1.0f) < 1.0E-4f && this.f92314g.f92267a == this.f92313f.f92267a;
    }

    /* JADX INFO: renamed from: h */
    public long m87710h(long j10) {
        if (this.f92323p < 1024) {
            return (long) (((double) this.f92311d) * j10);
        }
        long jM87698n = this.f92322o - ((long) ((C17984l) C18598a.m90016e(this.f92318k)).m87698n());
        int i10 = this.f92316i.f92267a;
        int i11 = this.f92315h.f92267a;
        long j11 = this.f92323p;
        return i10 == i11 ? C18643w0.m90393V0(j10, jM87698n, j11) : C18643w0.m90393V0(j10, jM87698n * ((long) i10), j11 * ((long) i11));
    }

    /* JADX INFO: renamed from: i */
    public long m87711i(long j10) {
        if (this.f92323p < 1024) {
            return (long) (j10 / ((double) this.f92311d));
        }
        long jM87698n = this.f92322o - ((long) ((C17984l) C18598a.m90016e(this.f92318k)).m87698n());
        int i10 = this.f92316i.f92267a;
        int i11 = this.f92315h.f92267a;
        long j11 = this.f92323p;
        return i10 == i11 ? C18643w0.m90393V0(j10, j11, jM87698n) : C18643w0.m90393V0(j10, j11 * ((long) i11), jM87698n * ((long) i10));
    }

    @Override // p593r2.InterfaceC17979g
    public boolean isActive() {
        if (this.f92314g.f92267a != -1) {
            return this.f92309b || !m87709g();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public void m87712j(int i10) {
        C18598a.m90012a(i10 == -1 || i10 > 0);
        this.f92310c = i10;
    }

    /* JADX INFO: renamed from: k */
    public void m87713k(float f10) {
        C18598a.m90012a(f10 > LlmConfig.TEMPERATURE_MIN);
        if (this.f92312e != f10) {
            this.f92312e = f10;
            this.f92317j = true;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m87714l(float f10) {
        C18598a.m90012a(f10 > LlmConfig.TEMPERATURE_MIN);
        if (this.f92311d != f10) {
            this.f92311d = f10;
            this.f92317j = true;
        }
    }

    @Override // p593r2.InterfaceC17979g
    public void reset() {
        this.f92311d = 1.0f;
        this.f92312e = 1.0f;
        InterfaceC17979g.a aVar = InterfaceC17979g.a.f92266e;
        this.f92313f = aVar;
        this.f92314g = aVar;
        this.f92315h = aVar;
        this.f92316i = aVar;
        ByteBuffer byteBuffer = InterfaceC17979g.f92265a;
        this.f92319l = byteBuffer;
        this.f92320m = byteBuffer.asShortBuffer();
        this.f92321n = byteBuffer;
        this.f92310c = -1;
        this.f92317j = false;
        this.f92318k = null;
        this.f92322o = 0L;
        this.f92323p = 0L;
        this.f92324q = false;
    }

    public C17985m() {
        this(false);
    }
}
