package p593r2;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Queue;
import p631t2.C18598a;
import p631t2.C18619k0;
import p631t2.C18643w0;
import p631t2.C18646y;
import p631t2.InterfaceC18629p0;

/* JADX INFO: renamed from: r2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C17986n implements InterfaceC17979g {

    /* JADX INFO: renamed from: b */
    public final Object f92325b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17987o f92326c;

    /* JADX INFO: renamed from: d */
    public final C17988p f92327d;

    /* JADX INFO: renamed from: e */
    public final C18646y f92328e;

    /* JADX INFO: renamed from: f */
    public final Queue<InterfaceC18629p0> f92329f;

    /* JADX INFO: renamed from: g */
    public float f92330g;

    /* JADX INFO: renamed from: h */
    public long f92331h;

    /* JADX INFO: renamed from: i */
    public boolean f92332i;

    /* JADX INFO: renamed from: j */
    public InterfaceC17979g.a f92333j;

    /* JADX INFO: renamed from: k */
    public InterfaceC17979g.a f92334k;

    /* JADX INFO: renamed from: l */
    public InterfaceC17979g.a f92335l;

    /* JADX INFO: renamed from: m */
    public boolean f92336m;

    public C17986n(InterfaceC17987o interfaceC17987o) {
        InterfaceC17979g.a aVar = InterfaceC17979g.a.f92266e;
        this.f92334k = aVar;
        this.f92335l = aVar;
        this.f92333j = aVar;
        this.f92326c = interfaceC17987o;
        Object obj = new Object();
        this.f92325b = obj;
        this.f92327d = new C17988p(obj, true);
        this.f92328e = new C18646y();
        this.f92329f = new ArrayDeque();
        m87718j(true);
    }

    /* JADX INFO: renamed from: g */
    public static long m87715g(InterfaceC17987o interfaceC17987o, int i10, long j10) {
        return C18643w0.m90391U0(m87716h(interfaceC17987o, i10, C18643w0.m90397X0(j10, i10, 1000000L, RoundingMode.HALF_EVEN)), i10);
    }

    /* JADX INFO: renamed from: h */
    public static long m87716h(InterfaceC17987o interfaceC17987o, int i10, long j10) {
        C18598a.m90012a(interfaceC17987o != null);
        C18598a.m90012a(i10 > 0);
        long j11 = 0;
        C18598a.m90012a(j10 >= 0);
        long jM87685k = 0;
        while (j11 < j10) {
            long jM90177b = C18619k0.m90177b(interfaceC17987o, j11, i10);
            if (jM90177b == -1 || jM90177b > j10) {
                jM90177b = j10;
            }
            float fM90178c = C18619k0.m90178c(interfaceC17987o, j11, i10);
            jM87685k += C17984l.m87685k(i10, i10, fM90178c, fM90178c, jM90177b - j11);
            j11 = jM90177b;
        }
        return jM87685k;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: a */
    public boolean mo383a() {
        return this.f92336m && this.f92327d.mo383a();
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo384b() {
        return this.f92327d.mo384b();
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public void mo330c(ByteBuffer byteBuffer) {
        InterfaceC17979g.a aVar;
        int i10;
        synchronized (this.f92325b) {
            aVar = this.f92333j;
        }
        float fM90178c = C18619k0.m90178c(this.f92326c, this.f92331h, aVar.f92267a);
        long jM90177b = C18619k0.m90177b(this.f92326c, this.f92331h, aVar.f92267a);
        m87719k(fM90178c);
        int iLimit = byteBuffer.limit();
        if (jM90177b != -1) {
            i10 = (int) ((jM90177b - this.f92331h) * ((long) aVar.f92270d));
            byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + i10));
        } else {
            i10 = -1;
        }
        long jPosition = byteBuffer.position();
        this.f92327d.mo330c(byteBuffer);
        if (i10 != -1 && ((long) byteBuffer.position()) - jPosition == i10) {
            this.f92327d.mo87665d();
            this.f92332i = true;
        }
        long jPosition2 = ((long) byteBuffer.position()) - jPosition;
        C18598a.m90019h(jPosition2 % ((long) aVar.f92270d) == 0, "A frame was not queued completely.");
        this.f92331h += jPosition2 / ((long) aVar.f92270d);
        byteBuffer.limit(iLimit);
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: d */
    public void mo87665d() {
        this.f92336m = true;
        if (this.f92332i) {
            return;
        }
        this.f92327d.mo87665d();
        this.f92332i = true;
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: e */
    public long mo385e(long j10) {
        return C18619k0.m90176a(this.f92326c, j10);
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: f */
    public InterfaceC17979g.a mo87666f(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        this.f92334k = aVar;
        InterfaceC17979g.a aVarMo87666f = this.f92327d.mo87666f(aVar);
        this.f92335l = aVarMo87666f;
        return aVarMo87666f;
    }

    @Override // p593r2.InterfaceC17979g
    public void flush() {
        this.f92336m = false;
        m87718j(false);
        synchronized (this.f92325b) {
            this.f92333j = this.f92334k;
            this.f92327d.flush();
            m87717i();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m87717i() {
        synchronized (this.f92325b) {
            try {
                if (this.f92333j.f92267a == -1) {
                    return;
                }
                while (!this.f92329f.isEmpty()) {
                    this.f92329f.remove().m90242a(m87715g(this.f92326c, this.f92333j.f92267a, this.f92328e.m90476f()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p593r2.InterfaceC17979g
    public boolean isActive() {
        return !this.f92335l.equals(InterfaceC17979g.a.f92266e);
    }

    /* JADX INFO: renamed from: j */
    public final void m87718j(boolean z10) {
        if (z10) {
            this.f92330g = 1.0f;
        }
        this.f92331h = 0L;
        this.f92332i = false;
    }

    /* JADX INFO: renamed from: k */
    public final void m87719k(float f10) {
        if (f10 != this.f92330g) {
            this.f92330g = f10;
            this.f92327d.m87724i(f10);
            this.f92327d.m87723h(f10);
            this.f92327d.flush();
            this.f92332i = false;
        }
    }

    @Override // p593r2.InterfaceC17979g
    public void reset() {
        flush();
        InterfaceC17979g.a aVar = InterfaceC17979g.a.f92266e;
        this.f92334k = aVar;
        this.f92335l = aVar;
        synchronized (this.f92325b) {
            this.f92333j = aVar;
            this.f92328e.m90472b();
            this.f92329f.clear();
        }
        m87718j(true);
        this.f92327d.reset();
    }
}
