package p718x2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import kg.C15369i0;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;
import p614rp.C18248r0;
import p631t2.C18598a;
import p631t2.C18632r;

/* JADX INFO: renamed from: x2.y2 */
/* JADX INFO: loaded from: classes.dex */
public final class C19929y2 {

    /* JADX INFO: renamed from: a */
    public final Deque<C17586t> f98825a;

    /* JADX INFO: renamed from: b */
    public final Deque<C17586t> f98826b;

    /* JADX INFO: renamed from: c */
    public final int f98827c;

    /* JADX INFO: renamed from: d */
    public final boolean f98828d;

    public C19929y2(boolean z10, int i10) {
        this.f98827c = i10;
        this.f98828d = z10;
        this.f98825a = new ArrayDeque(i10);
        this.f98826b = new ArrayDeque(i10);
    }

    /* JADX INFO: renamed from: a */
    public int m94545a() {
        return this.f98827c;
    }

    /* JADX INFO: renamed from: b */
    public final void m94546b(InterfaceC17584s interfaceC17584s, int i10, int i11) throws C18632r.a {
        C18598a.m90018g(this.f98825a.isEmpty());
        C18598a.m90018g(this.f98826b.isEmpty());
        for (int i12 = 0; i12 < this.f98827c; i12++) {
            this.f98825a.add(interfaceC17584s.mo5736b(C18632r.m90308r(i10, i11, this.f98828d), i10, i11));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m94547c() throws C18632r.a {
        Iterator<C17586t> itM94553i = m94553i();
        while (itM94553i.hasNext()) {
            itM94553i.next().m85840a();
        }
        this.f98825a.clear();
        this.f98826b.clear();
    }

    /* JADX INFO: renamed from: d */
    public void m94548d(InterfaceC17584s interfaceC17584s, int i10, int i11) throws C18632r.a {
        if (!m94555k()) {
            m94546b(interfaceC17584s, i10, i11);
            return;
        }
        C17586t next = m94553i().next();
        if (next.f89711d == i10 && next.f89712e == i11) {
            return;
        }
        m94547c();
        m94546b(interfaceC17584s, i10, i11);
    }

    /* JADX INFO: renamed from: e */
    public void m94549e() {
        this.f98825a.addAll(this.f98826b);
        this.f98826b.clear();
    }

    /* JADX INFO: renamed from: f */
    public void m94550f() {
        C18598a.m90018g(!this.f98826b.isEmpty());
        this.f98825a.add(this.f98826b.remove());
    }

    /* JADX INFO: renamed from: g */
    public void m94551g(C17586t c17586t) {
        C18598a.m90018g(this.f98826b.contains(c17586t));
        this.f98826b.remove(c17586t);
        this.f98825a.add(c17586t);
    }

    /* JADX INFO: renamed from: h */
    public int m94552h() {
        return !m94555k() ? this.f98827c : this.f98825a.size();
    }

    /* JADX INFO: renamed from: i */
    public final Iterator<C17586t> m94553i() {
        return C15369i0.m79510c(this.f98825a, this.f98826b).iterator();
    }

    /* JADX INFO: renamed from: j */
    public C17586t m94554j() {
        if (this.f98826b.isEmpty()) {
            return null;
        }
        return this.f98826b.getLast();
    }

    /* JADX INFO: renamed from: k */
    public boolean m94555k() {
        return m94553i().hasNext();
    }

    /* JADX INFO: renamed from: l */
    public boolean m94556l(C17586t c17586t) {
        return this.f98826b.contains(c17586t);
    }

    /* JADX INFO: renamed from: m */
    public C17586t m94557m() {
        if (this.f98825a.isEmpty()) {
            C18248r0.m88772a("Textures are all in use. Please release in-use textures before calling useTexture.");
            return null;
        }
        C17586t c17586tRemove = this.f98825a.remove();
        this.f98826b.add(c17586tRemove);
        return c17586tRemove;
    }
}
