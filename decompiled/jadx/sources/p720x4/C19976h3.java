package p720x4;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.C1072a;
import androidx.media3.effect.C1087l;
import androidx.media3.effect.SingleInputVideoGraph;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import kg.AbstractC15407z;
import p490n6.C16412h0;
import p518og.C16853q;
import p567q2.C17549a0;
import p567q2.C17564i;
import p567q2.C17567j0;
import p567q2.C17581q0;
import p567q2.C17590w;
import p567q2.InterfaceC17570l;
import p567q2.InterfaceC17574n;
import p567q2.InterfaceC17579p0;
import p567q2.InterfaceC17583r0;
import p567q2.InterfaceC17585s0;
import p631t2.C18598a;
import p631t2.InterfaceC18624n;
import p631t2.InterfaceC18631q0;
import p692w2.C19652f;

/* JADX INFO: renamed from: x4.h3 */
/* JADX INFO: loaded from: classes.dex */
public final class C19976h3 extends AbstractC19970g2 {

    /* JADX INFO: renamed from: e */
    public final c f99092e;

    /* JADX INFO: renamed from: f */
    public final a f99093f;

    /* JADX INFO: renamed from: g */
    public final C19652f f99094g;

    /* JADX INFO: renamed from: h */
    public volatile long f99095h;

    /* JADX INFO: renamed from: i */
    public long f99096i;

    /* JADX INFO: renamed from: j */
    public boolean f99097j;

    /* JADX INFO: renamed from: x4.h3$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19977i.b f99098a;

        /* JADX INFO: renamed from: b */
        public final C1072a f99099b;

        /* JADX INFO: renamed from: c */
        public final AbstractC15407z<Integer> f99100c;

        /* JADX INFO: renamed from: d */
        public final List<String> f99101d;

        /* JADX INFO: renamed from: e */
        public final C20010p2 f99102e;

        /* JADX INFO: renamed from: f */
        public final C20029u1 f99103f;

        /* JADX INFO: renamed from: g */
        public final String f99104g;

        /* JADX INFO: renamed from: h */
        public final int f99105h;

        /* JADX INFO: renamed from: i */
        public final LogSessionId f99106i;

        /* JADX INFO: renamed from: j */
        public C17567j0 f99107j;

        /* JADX INFO: renamed from: k */
        public volatile InterfaceC19977i f99108k;

        /* JADX INFO: renamed from: l */
        public volatile int f99109l;

        /* JADX INFO: renamed from: m */
        public volatile boolean f99110m;

        public a(InterfaceC19977i.b bVar, C1072a c1072a, AbstractC15407z<Integer> abstractC15407z, List<String> list, C20010p2 c20010p2, C20029u1 c20029u1, LogSessionId logSessionId) {
            C18598a.m90012a(c1072a.f4677E != null);
            this.f99098a = bVar;
            this.f99099b = c1072a;
            this.f99100c = abstractC15407z;
            this.f99101d = list;
            this.f99102e = c20010p2;
            this.f99103f = c20029u1;
            this.f99106i = logSessionId;
            Pair<String, Integer> pairM94802f = m94802f(c1072a, c20010p2);
            this.f99104g = (String) pairM94802f.first;
            this.f99105h = ((Integer) pairM94802f.second).intValue();
        }

        /* JADX INFO: renamed from: a */
        public static C20010p2 m94801a(C20010p2 c20010p2, boolean z10, C1072a c1072a, C1072a c1072a2, int i10) {
            C20010p2.b bVarM94979a = c20010p2.m94979a();
            if (c20010p2.f99313d != i10) {
                bVarM94979a.m94982c(i10);
            }
            if (!Objects.equals(c1072a.f4704o, c1072a2.f4704o)) {
                bVarM94979a.m94984e(c1072a2.f4704o);
            }
            if (z10) {
                int i11 = c1072a.f4711v;
                int i12 = c1072a2.f4711v;
                if (i11 != i12) {
                    bVarM94979a.m94983d(i12);
                }
            } else {
                int i13 = c1072a.f4712w;
                int i14 = c1072a2.f4712w;
                if (i13 != i14) {
                    bVarM94979a.m94983d(i14);
                }
            }
            return bVarM94979a.m94980a();
        }

        /* JADX INFO: renamed from: f */
        public static Pair<String, Integer> m94802f(C1072a c1072a, C20010p2 c20010p2) {
            String str = (String) C18598a.m90016e(c1072a.f4704o);
            String str2 = c20010p2.f99312c;
            if (str2 != null) {
                str = str2;
            } else if (C17549a0.m85624m(str)) {
                str = "video/hevc";
            }
            return C19961e3.m94735f(c20010p2.f99313d, str, c1072a.f4677E);
        }

        /* JADX INFO: renamed from: b */
        public int m94803b() {
            return this.f99105h;
        }

        /* JADX INFO: renamed from: c */
        public ByteBuffer m94804c() throws C20013q1 {
            if (this.f99108k != null) {
                return this.f99108k.mo94833k();
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public MediaCodec.BufferInfo m94805d() throws C20013q1 {
            if (this.f99108k != null) {
                return this.f99108k.mo94830h();
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public C1072a m94806e() throws C20013q1 {
            if (this.f99108k == null) {
                return null;
            }
            C1072a c1072aMo94824b = this.f99108k.mo94824b();
            return (c1072aMo94824b == null || this.f99109l == 0) ? c1072aMo94824b : c1072aMo94824b.m5405b().m5488x0(this.f99109l).m5454P();
        }

        /* JADX INFO: renamed from: g */
        public final C17564i m94807g() {
            if ((!C17564i.m85714i(this.f99099b.f4677E) || this.f99105h == 0) && !C17564i.f89480i.equals(this.f99099b.f4677E)) {
                return (C17564i) C18598a.m90016e(this.f99099b.f4677E);
            }
            return C17564i.f89479h;
        }

        /* JADX INFO: renamed from: h */
        public C17567j0 m94808h(int i10, int i11) throws C20013q1 {
            if (this.f99110m) {
                return null;
            }
            C17567j0 c17567j0 = this.f99107j;
            if (c17567j0 != null) {
                return c17567j0;
            }
            if (i10 < i11) {
                this.f99109l = 90;
                i11 = i10;
                i10 = i11;
            }
            if (this.f99099b.f4673A % 180 == this.f99109l % 180) {
                this.f99109l = this.f99099b.f4673A;
            }
            if (!this.f99100c.contains(Integer.valueOf(this.f99109l))) {
                int i12 = (this.f99109l + 180) % 360;
                if (this.f99100c.contains(Integer.valueOf(i12))) {
                    this.f99109l = i12;
                } else {
                    this.f99109l = this.f99100c.get(0).intValue();
                    int i13 = i11;
                    i11 = i10;
                    i10 = i13;
                }
            }
            C1072a c1072aM5454P = new C1072a.b().m5453D0(i10).m5472h0(i11).m5488x0(0).m5470f0(this.f99099b.f4715z).m5489y0(this.f99104g).m5460V(m94807g()).m5459U(this.f99099b.f4700k).m5454P();
            this.f99108k = this.f99098a.mo94782b(c1072aM5454P.m5405b().m5489y0(AbstractC19970g2.m94772j(c1072aM5454P, this.f99101d)).m5454P(), this.f99106i);
            C1072a c1072aMo94835m = this.f99108k.mo94835m();
            this.f99103f.m95042c(m94801a(this.f99102e, this.f99109l != 0, c1072aM5454P, c1072aMo94835m, this.f99105h));
            this.f99107j = new C17567j0(this.f99108k.mo94826d(), c1072aMo94835m.f4711v, c1072aMo94835m.f4712w, this.f99109l, true);
            if (this.f99110m) {
                this.f99108k.release();
            }
            return this.f99107j;
        }

        /* JADX INFO: renamed from: i */
        public boolean m94809i() {
            return this.f99108k != null && this.f99108k.mo94823a();
        }

        /* JADX INFO: renamed from: j */
        public void m94810j() {
            if (this.f99108k != null) {
                this.f99108k.release();
            }
            this.f99110m = true;
        }

        /* JADX INFO: renamed from: k */
        public void m94811k(boolean z10) throws C20013q1 {
            if (this.f99108k != null) {
                this.f99108k.mo94831i(z10);
            }
        }

        /* JADX INFO: renamed from: l */
        public void m94812l() throws C20013q1 {
            if (this.f99108k != null) {
                this.f99108k.mo94832j();
            }
        }
    }

    /* JADX INFO: renamed from: x4.h3$b */
    public static final class b implements InterfaceC20037w1 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17585s0 f99111a;

        /* JADX INFO: renamed from: b */
        public final int f99112b;

        /* JADX INFO: renamed from: c */
        public final long f99113c;

        /* JADX INFO: renamed from: d */
        public final AtomicLong f99114d = new AtomicLong();

        public b(InterfaceC17585s0 interfaceC17585s0, int i10, long j10) {
            this.f99111a = interfaceC17585s0;
            this.f99112b = i10;
            this.f99113c = j10;
        }

        /* JADX INFO: renamed from: i */
        public static C1072a m94813i(C1072a c1072a) {
            return c1072a.f4673A % 180 == 0 ? c1072a : c1072a.m5405b().m5453D0(c1072a.f4712w).m5472h0(c1072a.f4711v).m5488x0(0).m5454P();
        }

        /* JADX INFO: renamed from: j */
        public static int m94814j(String str) {
            if (C17549a0.m85624m(str)) {
                return 2;
            }
            if (str.equals("video/raw")) {
                return 3;
            }
            if (C17549a0.m85626o(str)) {
                return 1;
            }
            C16412h0.m82600a("MIME type not supported ".concat(str));
            return 0;
        }

        /* JADX INFO: renamed from: k */
        public static boolean m94815k(C20047z c20047z) {
            String scheme;
            C17590w.h hVar = c20047z.f99522a.f89736b;
            if (hVar == null || (scheme = hVar.f89831a.getScheme()) == null) {
                return false;
            }
            return scheme.equals("transformer_surface_asset");
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: b */
        public int mo94757b(Bitmap bitmap, InterfaceC18631q0 interfaceC18631q0) {
            return this.f99111a.mo5556h(this.f99112b, bitmap, interfaceC18631q0) ? 1 : 2;
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: c */
        public int mo94758c() {
            return this.f99111a.mo5560l(this.f99112b);
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: d */
        public Surface mo94759d() {
            return this.f99111a.mo5557i(this.f99112b);
        }

        @Override // p720x4.InterfaceC19955d2
        /* JADX INFO: renamed from: e */
        public void mo94668e(C20047z c20047z, long j10, C1072a c1072a, boolean z10) {
            boolean zM94815k = m94815k(c20047z);
            long jM95150b = c20047z.m95150b(j10);
            if (c1072a != null) {
                C1072a c1072aM94813i = m94813i(c1072a);
                this.f99111a.mo5554f(this.f99112b, zM94815k ? 4 : m94814j((String) C18598a.m90016e(c1072aM94813i.f4704o)), c1072aM94813i, c20047z.f99528g.f99018b, this.f99114d.get() + this.f99113c);
            }
            this.f99114d.addAndGet(jM95150b);
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: g */
        public void mo94760g() {
            this.f99111a.mo5562n(this.f99112b);
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: h */
        public boolean mo94761h(long j10) {
            return this.f99111a.mo5552d(this.f99112b);
        }
    }

    /* JADX INFO: renamed from: x4.h3$c */
    public final class c implements InterfaceC17585s0.b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17585s0 f99115a;

        /* JADX INFO: renamed from: b */
        public final Object f99116b = new Object();

        /* JADX INFO: renamed from: c */
        public final InterfaceC18624n<C20013q1> f99117c;

        /* JADX INFO: renamed from: d */
        public final boolean f99118d;

        /* JADX INFO: renamed from: e */
        public final long f99119e;

        /* JADX INFO: renamed from: f */
        public final int f99120f;

        /* JADX INFO: renamed from: g */
        public int f99121g;

        /* JADX INFO: renamed from: h */
        public int f99122h;

        public c(Context context, InterfaceC17585s0.a aVar, C17564i c17564i, InterfaceC17570l interfaceC17570l, InterfaceC17579p0 interfaceC17579p0, List<InterfaceC17574n> list, InterfaceC18624n<C20013q1> interfaceC18624n, long j10, int i10, boolean z10) throws C17581q0 {
            this.f99117c = interfaceC18624n;
            this.f99118d = z10;
            this.f99119e = j10;
            this.f99120f = i10;
            InterfaceC17585s0 interfaceC17585s0Mo5563a = aVar.mo5563a(context, c17564i, interfaceC17570l, this, C16853q.m84205a(), j10, z10);
            this.f99115a = interfaceC17585s0Mo5563a;
            interfaceC17585s0Mo5563a.mo5555g(list);
            interfaceC17585s0Mo5563a.mo5559k(interfaceC17579p0);
        }

        @Override // p567q2.InterfaceC17585s0.b
        /* JADX INFO: renamed from: a */
        public void mo78689a(long j10, boolean z10) {
            if (this.f99118d) {
                return;
            }
            synchronized (this.f99116b) {
                this.f99122h++;
            }
            m94820j();
        }

        @Override // p567q2.InterfaceC17585s0.b
        /* JADX INFO: renamed from: b */
        public void mo78691b(C17581q0 c17581q0) {
            this.f99117c.accept(C20013q1.m95014f(c17581q0));
        }

        @Override // p567q2.InterfaceC17585s0.b
        /* JADX INFO: renamed from: c */
        public void mo78693c(long j10) {
            C19976h3.this.f99095h = j10;
            try {
                C19976h3.this.f99093f.m94812l();
            } catch (C20013q1 e10) {
                this.f99117c.accept(e10);
            }
        }

        @Override // p567q2.InterfaceC17585s0.b
        /* JADX INFO: renamed from: d */
        public void mo78695d(int i10, int i11) {
            C17567j0 c17567j0M94808h;
            try {
                c17567j0M94808h = C19976h3.this.f99093f.m94808h(i10, i11);
            } catch (C20013q1 e10) {
                this.f99117c.accept(e10);
                c17567j0M94808h = null;
            }
            this.f99115a.mo5551c(c17567j0M94808h);
        }

        /* JADX INFO: renamed from: f */
        public InterfaceC20037w1 m94816f(int i10) throws C17581q0 {
            this.f99115a.mo5561m(i10);
            return new b(this.f99115a, i10, this.f99119e);
        }

        /* JADX INFO: renamed from: g */
        public boolean m94817g() {
            boolean z10 = false;
            if (this.f99118d) {
                return false;
            }
            boolean z11 = C19976h3.this.f99095h != -9223372036854775807L;
            synchronized (this.f99116b) {
                if (this.f99121g == 0 && z11) {
                    z10 = true;
                }
            }
            return z10;
        }

        /* JADX INFO: renamed from: h */
        public boolean m94818h() {
            return this.f99115a.mo5558j();
        }

        /* JADX INFO: renamed from: i */
        public void m94819i() throws C17581q0 {
            this.f99115a.mo5550b();
        }

        /* JADX INFO: renamed from: j */
        public final void m94820j() {
            boolean z10;
            int i10;
            synchronized (this.f99116b) {
                try {
                    int i11 = this.f99122h;
                    if (i11 <= 0 || (i10 = this.f99121g) >= this.f99120f) {
                        z10 = false;
                    } else {
                        z10 = true;
                        this.f99121g = i10 + 1;
                        this.f99122h = i11 - 1;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z10) {
                this.f99115a.mo5549a(-3L);
            }
        }

        /* JADX INFO: renamed from: k */
        public void m94821k() {
            if (this.f99118d) {
                return;
            }
            synchronized (this.f99116b) {
                C18598a.m90018g(this.f99121g > 0);
                this.f99121g--;
            }
            m94820j();
        }

        /* JADX INFO: renamed from: l */
        public void m94822l() {
            this.f99115a.release();
        }
    }

    public C19976h3(Context context, C1072a c1072a, C20010p2 c20010p2, InterfaceC17579p0 interfaceC17579p0, List<InterfaceC17574n> list, InterfaceC17583r0.b bVar, InterfaceC19977i.b bVar2, C19950c2 c19950c2, InterfaceC18624n<C20013q1> interfaceC18624n, C20029u1 c20029u1, InterfaceC17570l interfaceC17570l, long j10, boolean z10, AbstractC15407z<Integer> abstractC15407z, int i10, LogSessionId logSessionId) throws C20013q1 {
        super(c1072a, c19950c2);
        boolean z11 = i10 < 1;
        this.f99095h = -9223372036854775807L;
        this.f99096i = -9223372036854775807L;
        C17564i c17564i = (C17564i) C18598a.m90016e(c1072a.f4677E);
        C17564i c17564iM85723a = c17564i.f89489c == 2 ? Objects.equals(c1072a.f4704o, "image/jpeg_r") ? new C17564i.b().m85726d(6).m85727e(7).m85725c(1).m85723a() : C17564i.f89479h : c17564i;
        a aVar = new a(bVar2, c1072a.m5405b().m5460V(c17564iM85723a).m5454P(), abstractC15407z, c19950c2.m94691i(2), c20010p2, c20029u1, logSessionId);
        this.f99093f = aVar;
        this.f99094g = new C19652f(0);
        if (aVar.m94803b() == 2 && C17564i.m85714i(c17564i)) {
            c17564iM85723a = C17564i.f89479h;
        }
        try {
            c cVar = new c(context, z10 ? new C1087l.e(bVar) : new SingleInputVideoGraph.Factory(bVar), c17564iM85723a, interfaceC17570l, interfaceC17579p0, list, interfaceC18624n, j10, i10, z11);
            this.f99092e = cVar;
            cVar.m94819i();
        } catch (C17581q0 e10) {
            throw C20013q1.m95014f(e10);
        }
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: k */
    public InterfaceC20037w1 mo94745k(C20047z c20047z, C1072a c1072a, int i10) throws C20013q1 {
        try {
            return this.f99092e.m94816f(i10);
        } catch (C17581q0 e10) {
            throw C20013q1.m95014f(e10);
        }
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: l */
    public C19652f mo94746l() throws C20013q1 {
        this.f99094g.f98245d = this.f99093f.m94804c();
        if (this.f99094g.f98245d == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) C18598a.m90016e(this.f99093f.m94805d());
        if (bufferInfo.presentationTimeUs == 0 && this.f99092e.m94818h() == this.f99097j && this.f99095h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.f99095h;
        }
        C19652f c19652f = this.f99094g;
        c19652f.f98247f = bufferInfo.presentationTimeUs;
        c19652f.m94049r(bufferInfo.flags);
        this.f99096i = bufferInfo.presentationTimeUs;
        return this.f99094g;
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: m */
    public C1072a mo94747m() throws C20013q1 {
        return this.f99093f.m94806e();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: n */
    public boolean mo94748n() {
        return this.f99093f.m94809i() || this.f99092e.m94817g();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: q */
    public void mo94750q() {
        this.f99092e.m94822l();
        this.f99093f.m94810j();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: r */
    public void mo94751r() throws C20013q1 {
        if (this.f99096i == 0) {
            this.f99097j = true;
        }
        this.f99093f.m94811k(false);
        this.f99092e.m94821k();
    }
}
