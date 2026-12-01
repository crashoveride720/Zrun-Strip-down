package p417jh;

import p732xg.C20164a;

/* JADX INFO: renamed from: jh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C14901b extends AbstractC14905f {
    public C14901b(C20164a c20164a) {
        super(c20164a);
    }

    @Override // p417jh.AbstractC14908i
    /* JADX INFO: renamed from: h */
    public void mo77324h(StringBuilder sb2, int i10) {
        if (i10 < 10000) {
            sb2.append("(3202)");
        } else {
            sb2.append("(3203)");
        }
    }

    @Override // p417jh.AbstractC14908i
    /* JADX INFO: renamed from: i */
    public int mo77325i(int i10) {
        return i10 < 10000 ? i10 : i10 - 10000;
    }
}
