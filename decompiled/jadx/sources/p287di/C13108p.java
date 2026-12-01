package p287di;

import p580qg.AbstractC17675j;
import p580qg.C17668c;
import p580qg.InterfaceC17681p;
import p732xg.C20173j;

/* JADX INFO: renamed from: di.p */
/* JADX INFO: loaded from: classes4.dex */
public class C13108p extends C13102j {

    /* JADX INFO: renamed from: c */
    public boolean f73795c;

    public C13108p(InterfaceC17681p interfaceC17681p) {
        super(interfaceC17681p);
        this.f73795c = true;
    }

    @Override // p287di.C13102j
    /* JADX INFO: renamed from: e */
    public C17668c mo70443e(AbstractC17675j abstractC17675j) {
        if (this.f73795c) {
            this.f73795c = false;
            return new C17668c(new C20173j(abstractC17675j.mo86243e()));
        }
        this.f73795c = true;
        return new C17668c(new C20173j(abstractC17675j));
    }
}
