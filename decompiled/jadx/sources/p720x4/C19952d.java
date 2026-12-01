package p720x4;

import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import kg.AbstractC15407z;
import p567q2.C17549a0;
import p593r2.C17978f;
import p593r2.C17982j;
import p593r2.C17983k;
import p593r2.C17985m;
import p593r2.C17986n;
import p593r2.InterfaceC17979g;
import p631t2.C18598a;
import p631t2.C18643w0;
import p692w2.C19652f;

/* JADX INFO: renamed from: x4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C19952d implements InterfaceC20037w1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17979g.a f98984a;

    /* JADX INFO: renamed from: b */
    public final Queue<C19652f> f98985b;

    /* JADX INFO: renamed from: c */
    public final Queue<C19652f> f98986c;

    /* JADX INFO: renamed from: d */
    public final Queue<a> f98987d;

    /* JADX INFO: renamed from: e */
    public final AtomicLong f98988e;

    /* JADX INFO: renamed from: f */
    public C20006o2 f98989f;

    /* JADX INFO: renamed from: g */
    public C19652f f98990g;

    /* JADX INFO: renamed from: h */
    public C17978f f98991h;

    /* JADX INFO: renamed from: i */
    public boolean f98992i;

    /* JADX INFO: renamed from: j */
    public boolean f98993j;

    /* JADX INFO: renamed from: k */
    public boolean f98994k;

    /* JADX INFO: renamed from: l */
    public boolean f98995l;

    /* JADX INFO: renamed from: m */
    public long f98996m;

    /* JADX INFO: renamed from: n */
    public long f98997n;

    /* JADX INFO: renamed from: o */
    public boolean f98998o;

    /* JADX INFO: renamed from: p */
    public boolean f98999p;

    /* JADX INFO: renamed from: x4.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C20047z f99000a;

        /* JADX INFO: renamed from: b */
        public final long f99001b;

        /* JADX INFO: renamed from: c */
        public final C1072a f99002c;

        /* JADX INFO: renamed from: d */
        public final boolean f99003d;

        public a(C20047z c20047z, long j10, C1072a c1072a, boolean z10) {
            this.f99000a = c20047z;
            this.f99001b = j10;
            this.f99002c = c1072a;
            this.f99003d = z10;
        }
    }

    public C19952d(InterfaceC17979g.a aVar, C20047z c20047z, C1072a c1072a) throws InterfaceC17979g.b {
        InterfaceC17979g.a aVar2 = new InterfaceC17979g.a(c1072a);
        C18598a.m90013b(C19947c.m94669h(aVar2), aVar2);
        this.f98985b = new ConcurrentLinkedQueue();
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i10 = 0; i10 < 10; i10++) {
            C19652f c19652f = new C19652f(2);
            c19652f.f98245d = byteBufferOrder;
            this.f98985b.add(c19652f);
        }
        this.f98986c = new ConcurrentLinkedQueue();
        this.f98987d = new ConcurrentLinkedQueue();
        this.f98989f = new C20006o2(aVar2);
        C17978f c17978fM94701l = m94701l(c20047z, c1072a, aVar2, aVar);
        this.f98991h = c17978fM94701l;
        c17978fM94701l.m87655b();
        InterfaceC17979g.a aVarM87658e = this.f98991h.m87658e();
        this.f98984a = aVarM87658e;
        C18598a.m90013b(aVarM87658e.f92269c == 2, aVarM87658e);
        this.f98988e = new AtomicLong(-9223372036854775807L);
        this.f98996m = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: l */
    public static C17978f m94701l(C20047z c20047z, C1072a c1072a, InterfaceC17979g.a aVar, InterfaceC17979g.a aVar2) throws InterfaceC17979g.b {
        int i10;
        int i11;
        AbstractC15407z.a aVar3 = new AbstractC15407z.a();
        if (c20047z.f99525d && c1072a != null && c1072a.f4701l != null) {
            aVar3.mo79454a(new C17986n(new C19980i2(c1072a.f4701l)));
        }
        aVar3.m79745k(c20047z.f99528g.f99017a);
        if (aVar2.f92267a != -1) {
            C17985m c17985m = new C17985m();
            c17985m.m87712j(aVar2.f92267a);
            aVar3.mo79454a(c17985m);
        }
        int i12 = aVar2.f92268b;
        if (i12 == 1 || i12 == 2) {
            C17982j c17982j = new C17982j();
            c17982j.m87669m(C17983k.m87673d(1, aVar2.f92268b));
            c17982j.m87669m(C17983k.m87673d(2, aVar2.f92268b));
            aVar3.mo79454a(c17982j);
        }
        C17978f c17978f = new C17978f(aVar3.m79747m());
        InterfaceC17979g.a aVarM87654a = c17978f.m87654a(aVar);
        int i13 = aVar2.f92267a;
        if ((i13 == -1 || i13 == aVarM87654a.f92267a) && (((i10 = aVar2.f92268b) == -1 || i10 == aVarM87654a.f92268b) && ((i11 = aVar2.f92269c) == -1 || i11 == aVarM87654a.f92269c))) {
            return c17978f;
        }
        throw new InterfaceC17979g.b("Audio can not be modified to match downstream format", aVar);
    }

    @Override // p720x4.InterfaceC19965f2
    /* JADX INFO: renamed from: a */
    public boolean mo94702a() {
        if (this.f98995l) {
            return false;
        }
        C18598a.m90018g(this.f98987d.isEmpty());
        C19652f c19652fRemove = this.f98985b.remove();
        this.f98986c.add(c19652fRemove);
        this.f98988e.compareAndSet(-9223372036854775807L, c19652fRemove.f98247f);
        return true;
    }

    @Override // p720x4.InterfaceC19955d2
    /* JADX INFO: renamed from: e */
    public void mo94668e(C20047z c20047z, long j10, C1072a c1072a, boolean z10) {
        if (c1072a == null) {
            C18598a.m90019h(j10 != -9223372036854775807L, "Could not generate silent audio because duration is unknown.");
        } else {
            C18598a.m90018g(C17549a0.m85623l(c1072a.f4704o));
            InterfaceC17979g.a aVar = new InterfaceC17979g.a(c1072a);
            C18598a.m90019h(C19947c.m94669h(aVar), aVar);
        }
        this.f98987d.add(new a(c20047z, j10, c1072a, z10));
    }

    @Override // p720x4.InterfaceC19965f2
    /* JADX INFO: renamed from: f */
    public C19652f mo94703f() {
        if (this.f98995l || !this.f98987d.isEmpty()) {
            return null;
        }
        return this.f98985b.peek();
    }

    /* JADX INFO: renamed from: i */
    public final void m94704i() {
        this.f98989f.m94964a(this.f98996m - m94707m());
        this.f98998o = true;
        if (this.f98999p) {
            this.f98994k = true;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m94705j(C19652f c19652f) {
        c19652f.mo9047f();
        c19652f.f98247f = 0L;
        this.f98985b.add(c19652f);
    }

    /* JADX INFO: renamed from: k */
    public final void m94706k() throws InterfaceC17979g.b {
        InterfaceC17979g.a aVar;
        a aVar2 = (a) C18598a.m90020i(this.f98987d.poll());
        this.f98997n = 0L;
        this.f98999p = aVar2.f99003d;
        this.f98998o = false;
        if (aVar2.f99002c != null) {
            this.f98996m = aVar2.f99001b;
            aVar = new InterfaceC17979g.a(aVar2.f99002c);
            this.f98989f = new C20006o2(aVar);
        } else {
            if (aVar2.f99000a.f99528g.f99017a.isEmpty()) {
                this.f98996m = aVar2.f99000a.m95150b(aVar2.f99001b);
            } else {
                this.f98996m = aVar2.f99001b;
            }
            InterfaceC17979g.a aVar3 = this.f98989f.f99291a;
            this.f98988e.compareAndSet(-9223372036854775807L, 0L);
            m94704i();
            aVar = aVar3;
        }
        if (this.f98992i) {
            this.f98991h = m94701l(aVar2.f99000a, aVar2.f99002c, aVar, this.f98984a);
        }
        this.f98991h.m87655b();
        this.f98993j = false;
        this.f98992i = true;
    }

    /* JADX INFO: renamed from: m */
    public final long m94707m() {
        long j10 = this.f98997n;
        InterfaceC17979g.a aVar = this.f98989f.f99291a;
        return C18643w0.m90391U0(j10 / ((long) aVar.f92270d), aVar.f92267a);
    }

    /* JADX INFO: renamed from: n */
    public final ByteBuffer m94708n() {
        if (this.f98989f.m94966c()) {
            return this.f98989f.m94965b();
        }
        C19652f c19652f = this.f98990g;
        if (c19652f != null) {
            ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90020i(c19652f.f98245d);
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            m94705j((C19652f) C18598a.m90020i(this.f98990g));
            this.f98990g = null;
        }
        C19652f c19652fPoll = this.f98986c.poll();
        if (c19652fPoll == null) {
            if (!this.f98987d.isEmpty() && m94717w()) {
                m94704i();
            }
            return InterfaceC17979g.f92265a;
        }
        ByteBuffer byteBuffer2 = c19652fPoll.f98245d;
        this.f98993j = c19652fPoll.m94044l();
        if (byteBuffer2 != null && byteBuffer2.hasRemaining() && !this.f98993j) {
            this.f98990g = c19652fPoll;
            this.f98997n += (long) byteBuffer2.remaining();
            return byteBuffer2;
        }
        m94705j(c19652fPoll);
        if (this.f98993j && m94717w()) {
            m94704i();
        }
        return InterfaceC17979g.f92265a;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m94709o() {
        if (this.f98989f.m94966c()) {
            ByteBuffer byteBufferM94965b = this.f98989f.m94965b();
            this.f98991h.m87663j(byteBufferM94965b);
            if (byteBufferM94965b.hasRemaining()) {
                return false;
            }
            if (this.f98989f.m94966c()) {
                return true;
            }
            this.f98991h.m87662i();
            return false;
        }
        C19652f c19652fPeek = this.f98986c.peek();
        if (c19652fPeek == null) {
            if (!this.f98987d.isEmpty()) {
                if (m94717w()) {
                    m94704i();
                    return true;
                }
                this.f98991h.m87662i();
            }
            return false;
        }
        if (c19652fPeek.m94044l()) {
            if (m94717w()) {
                m94704i();
                m94705j(this.f98986c.remove());
                return true;
            }
            this.f98991h.m87662i();
            this.f98993j = true;
            m94705j(this.f98986c.remove());
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c19652fPeek.f98245d);
        long jRemaining = byteBuffer.remaining();
        this.f98991h.m87663j(byteBuffer);
        this.f98997n += jRemaining - ((long) byteBuffer.remaining());
        if (byteBuffer.hasRemaining()) {
            return false;
        }
        m94705j(this.f98986c.remove());
        return true;
    }

    /* JADX INFO: renamed from: p */
    public ByteBuffer m94710p() throws InterfaceC17979g.b {
        ByteBuffer byteBufferM94712r = m94712r();
        if (byteBufferM94712r.hasRemaining()) {
            return byteBufferM94712r;
        }
        if (!m94714t() && !this.f98987d.isEmpty()) {
            m94706k();
        }
        return InterfaceC17979g.f92265a;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC17979g.a m94711q() {
        return this.f98984a;
    }

    /* JADX INFO: renamed from: r */
    public final ByteBuffer m94712r() {
        if (!this.f98992i) {
            return InterfaceC17979g.f92265a;
        }
        if (!this.f98991h.m87660g()) {
            return m94708n();
        }
        while (m94709o()) {
        }
        return this.f98991h.m87657d();
    }

    /* JADX INFO: renamed from: s */
    public long m94713s() {
        return this.f98988e.get();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m94714t() {
        ByteBuffer byteBuffer;
        if (!this.f98992i) {
            return false;
        }
        C19652f c19652f = this.f98990g;
        if ((c19652f == null || (byteBuffer = c19652f.f98245d) == null || !byteBuffer.hasRemaining()) && !this.f98989f.m94966c() && this.f98986c.isEmpty()) {
            return this.f98991h.m87660g() && !this.f98991h.m87659f();
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    public boolean m94715u() {
        if (m94714t() || !this.f98987d.isEmpty()) {
            return false;
        }
        if (this.f98996m != -9223372036854775807L) {
            return this.f98999p && (this.f98993j || this.f98994k);
        }
        return this.f98993j || this.f98994k;
    }

    /* JADX INFO: renamed from: v */
    public void m94716v() {
        this.f98991h.m87664k();
    }

    /* JADX INFO: renamed from: w */
    public final boolean m94717w() {
        if (this.f98998o) {
            return false;
        }
        long j10 = this.f98996m;
        return j10 != -9223372036854775807L && j10 - m94707m() > 2000;
    }
}
