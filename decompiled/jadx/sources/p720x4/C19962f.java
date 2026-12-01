package p720x4;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import java.util.Objects;
import kg.AbstractC15407z;
import p593r2.C17985m;
import p593r2.InterfaceC17979g;
import p631t2.C18598a;
import p692w2.C19652f;
import p718x2.C19874l;

/* JADX INFO: renamed from: x4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C19962f extends AbstractC19970g2 {

    /* JADX INFO: renamed from: e */
    public final InterfaceC19977i f99007e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC17979g.a f99008f;

    /* JADX INFO: renamed from: g */
    public final C19652f f99009g;

    /* JADX INFO: renamed from: h */
    public final C19652f f99010h;

    /* JADX INFO: renamed from: i */
    public final C19947c f99011i;

    /* JADX INFO: renamed from: j */
    public final C19952d f99012j;

    /* JADX INFO: renamed from: k */
    public final C1072a f99013k;

    /* JADX INFO: renamed from: l */
    public boolean f99014l;

    /* JADX INFO: renamed from: m */
    public long f99015m;

    public C19962f(C1072a c1072a, C1072a c1072a2, C20010p2 c20010p2, C20047z c20047z, AbstractC15407z<InterfaceC17979g> abstractC15407z, InterfaceC19957e.a aVar, InterfaceC19977i.b bVar, C19950c2 c19950c2, C20029u1 c20029u1, LogSessionId logSessionId) throws C20013q1 {
        super(c1072a, c19950c2);
        C17985m c17985m = new C17985m();
        C19947c c19947c = new C19947c(aVar, new AbstractC15407z.a().m79745k(abstractC15407z).mo79454a(c17985m).m79747m());
        this.f99011i = c19947c;
        this.f99013k = c1072a2;
        C19952d c19952dM94678j = c19947c.m94678j(c20047z, c1072a2);
        InterfaceC17979g.a aVarM94675f = c19947c.m94675f();
        C18598a.m90018g(!aVarM94675f.equals(InterfaceC17979g.a.f92266e));
        C1072a.b bVar2 = new C1072a.b();
        String str = c20010p2.f99311b;
        C1072a c1072aM5454P = bVar2.m5489y0(str == null ? (String) C18598a.m90016e(c1072a.f4704o) : str).m5490z0(aVarM94675f.f92267a).m5458T(aVarM94675f.f92268b).m5483s0(aVarM94675f.f92269c).m5459U(c1072a2.f4700k).m5454P();
        InterfaceC19977i interfaceC19977iMo94784d = bVar.mo94784d(c1072aM5454P.m5405b().m5489y0(AbstractC19970g2.m94772j(c1072aM5454P, c19950c2.m94691i(1))).m5454P(), logSessionId);
        this.f99007e = interfaceC19977iMo94784d;
        InterfaceC17979g.a aVar2 = new InterfaceC17979g.a(interfaceC19977iMo94784d.mo94825c());
        if (aVar2.f92267a != aVarM94675f.f92267a) {
            c19947c.m94679k();
            c17985m.m87712j(aVar2.f92267a);
            c19952dM94678j = c19947c.m94678j(c20047z, c1072a2);
            aVarM94675f = c19947c.m94675f();
        }
        this.f99012j = c19952dM94678j;
        this.f99008f = aVarM94675f;
        this.f99009g = new C19652f(0);
        this.f99010h = new C19652f(0);
        c20029u1.m95042c(m94744s(c20010p2, c1072aM5454P, interfaceC19977iMo94784d.mo94835m()));
    }

    /* JADX INFO: renamed from: s */
    public static C20010p2 m94744s(C20010p2 c20010p2, C1072a c1072a, C1072a c1072a2) {
        return Objects.equals(c1072a.f4704o, c1072a2.f4704o) ? c20010p2 : c20010p2.m94979a().m94981b(c1072a2.f4704o).m94980a();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: l */
    public C19652f mo94746l() throws C20013q1 {
        this.f99010h.f98245d = this.f99007e.mo94833k();
        C19652f c19652f = this.f99010h;
        if (c19652f.f98245d == null) {
            return null;
        }
        c19652f.f98247f = ((MediaCodec.BufferInfo) C18598a.m90016e(this.f99007e.mo94830h())).presentationTimeUs;
        this.f99010h.m94049r(1);
        return this.f99010h;
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: m */
    public C1072a mo94747m() throws C20013q1 {
        return this.f99007e.mo94824b();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: n */
    public boolean mo94748n() {
        return this.f99007e.mo94823a();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: p */
    public boolean mo94749p() throws C20013q1 {
        ByteBuffer byteBufferM94674e = this.f99011i.m94674e();
        if (!this.f99007e.mo94828f(this.f99009g)) {
            return false;
        }
        if (this.f99011i.m94676g()) {
            C19874l.m94509e("AudioGraph", "OutputEnded", Long.MIN_VALUE);
            m94755w();
            return false;
        }
        if (!byteBufferM94674e.hasRemaining()) {
            return false;
        }
        m94752t(byteBufferM94674e);
        return true;
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: q */
    public void mo94750q() {
        this.f99011i.m94679k();
        this.f99007e.release();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: r */
    public void mo94751r() throws C20013q1 {
        this.f99007e.mo94831i(false);
    }

    /* JADX INFO: renamed from: t */
    public final void m94752t(ByteBuffer byteBuffer) throws C20013q1 {
        ByteBuffer byteBuffer2 = (ByteBuffer) C18598a.m90016e(this.f99009g.f98245d);
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + byteBuffer2.capacity()));
        byteBuffer2.put(byteBuffer);
        this.f99009g.f98247f = m94754v();
        this.f99015m += (long) byteBuffer2.position();
        this.f99009g.m94049r(0);
        this.f99009g.m94058u();
        byteBuffer.limit(iLimit);
        this.f99007e.mo94827e(this.f99009g);
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public C19952d mo94745k(C20047z c20047z, C1072a c1072a, int i10) throws C20013q1 {
        if (this.f99014l) {
            return this.f99011i.m94678j(c20047z, c1072a);
        }
        this.f99014l = true;
        C18598a.m90018g(c1072a.equals(this.f99013k));
        return this.f99012j;
    }

    /* JADX INFO: renamed from: v */
    public final long m94754v() {
        long j10 = this.f99015m;
        InterfaceC17979g.a aVar = this.f99008f;
        return ((j10 / ((long) aVar.f92270d)) * 1000000) / ((long) aVar.f92267a);
    }

    /* JADX INFO: renamed from: w */
    public final void m94755w() throws C20013q1 {
        C18598a.m90018g(((ByteBuffer) C18598a.m90016e(this.f99009g.f98245d)).position() == 0);
        this.f99009g.f98247f = m94754v();
        this.f99009g.m94041e(4);
        this.f99009g.m94058u();
        this.f99007e.mo94827e(this.f99009g);
    }
}
