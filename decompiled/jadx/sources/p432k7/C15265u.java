package p432k7;

import java.util.ArrayList;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15640d;
import p572q7.C17635t;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: k7.u */
/* JADX INFO: loaded from: classes.dex */
public class C15265u implements InterfaceC15247c, AbstractC15637a.b {

    /* JADX INFO: renamed from: a */
    public final String f82531a;

    /* JADX INFO: renamed from: b */
    public final boolean f82532b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC15637a.b> f82533c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final C17635t.a f82534d;

    /* JADX INFO: renamed from: e */
    public final AbstractC15637a<?, Float> f82535e;

    /* JADX INFO: renamed from: f */
    public final AbstractC15637a<?, Float> f82536f;

    /* JADX INFO: renamed from: g */
    public final AbstractC15637a<?, Float> f82537g;

    public C15265u(AbstractC18014b abstractC18014b, C17635t c17635t) {
        this.f82531a = c17635t.m86130c();
        this.f82532b = c17635t.m86134g();
        this.f82534d = c17635t.m86133f();
        C15640d c15640dMo85148a = c17635t.m86132e().mo85148a();
        this.f82535e = c15640dMo85148a;
        C15640d c15640dMo85148a2 = c17635t.m86129b().mo85148a();
        this.f82536f = c15640dMo85148a2;
        C15640d c15640dMo85148a3 = c17635t.m86131d().mo85148a();
        this.f82537g = c15640dMo85148a3;
        abstractC18014b.m87812j(c15640dMo85148a);
        abstractC18014b.m87812j(c15640dMo85148a2);
        abstractC18014b.m87812j(c15640dMo85148a3);
        c15640dMo85148a.m80250a(this);
        c15640dMo85148a2.m80250a(this);
        c15640dMo85148a3.m80250a(this);
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        for (int i10 = 0; i10 < this.f82533c.size(); i10++) {
            this.f82533c.get(i10).mo78893a();
        }
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
    }

    /* JADX INFO: renamed from: c */
    public void m78934c(AbstractC15637a.b bVar) {
        this.f82533c.add(bVar);
    }

    /* JADX INFO: renamed from: h */
    public AbstractC15637a<?, Float> m78935h() {
        return this.f82536f;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC15637a<?, Float> m78936i() {
        return this.f82537g;
    }

    /* JADX INFO: renamed from: j */
    public AbstractC15637a<?, Float> m78937j() {
        return this.f82535e;
    }

    /* JADX INFO: renamed from: k */
    public C17635t.a m78938k() {
        return this.f82534d;
    }

    /* JADX INFO: renamed from: l */
    public boolean m78939l() {
        return this.f82532b;
    }
}
