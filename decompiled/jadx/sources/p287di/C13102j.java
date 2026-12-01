package p287di;

import java.util.ArrayList;
import java.util.List;
import p580qg.AbstractC17675j;
import p580qg.C17668c;
import p580qg.C17676k;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.InterfaceC17681p;
import p580qg.InterfaceC17686u;
import p732xg.C20173j;

/* JADX INFO: renamed from: di.j */
/* JADX INFO: loaded from: classes4.dex */
public class C13102j implements InterfaceC17686u {

    /* JADX INFO: renamed from: a */
    public InterfaceC17681p f73775a;

    /* JADX INFO: renamed from: b */
    public List<C17685t> f73776b = new ArrayList();

    public C13102j(InterfaceC17681p interfaceC17681p) {
        this.f73775a = interfaceC17681p;
    }

    @Override // p580qg.InterfaceC17686u
    /* JADX INFO: renamed from: a */
    public void mo70439a(C17685t c17685t) {
        this.f73776b.add(c17685t);
    }

    /* JADX INFO: renamed from: b */
    public C17683r m70440b(C17668c c17668c) {
        this.f73776b.clear();
        try {
            InterfaceC17681p interfaceC17681p = this.f73775a;
            return interfaceC17681p instanceof C17676k ? ((C17676k) interfaceC17681p).m86249d(c17668c) : interfaceC17681p.mo1149a(c17668c);
        } catch (Exception unused) {
            return null;
        } finally {
            this.f73775a.reset();
        }
    }

    /* JADX INFO: renamed from: c */
    public C17683r m70441c(AbstractC17675j abstractC17675j) {
        return m70440b(mo70443e(abstractC17675j));
    }

    /* JADX INFO: renamed from: d */
    public List<C17685t> m70442d() {
        return new ArrayList(this.f73776b);
    }

    /* JADX INFO: renamed from: e */
    public C17668c mo70443e(AbstractC17675j abstractC17675j) {
        return new C17668c(new C20173j(abstractC17675j));
    }
}
