package p429k4;

import java.util.Collections;
import java.util.List;
import p405j4.InterfaceC14745k;
import p618s2.C18339a;
import p631t2.C18598a;

/* JADX INFO: renamed from: k4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C15235f implements InterfaceC14745k {

    /* JADX INFO: renamed from: a */
    public final List<C18339a> f82366a;

    public C15235f(List<C18339a> list) {
        this.f82366a = list;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: a */
    public int mo76464a(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: b */
    public List<C18339a> mo76465b(long j10) {
        return j10 >= 0 ? this.f82366a : Collections.EMPTY_LIST;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: c */
    public long mo76466c(int i10) {
        C18598a.m90012a(i10 == 0);
        return 0L;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: d */
    public int mo76467d() {
        return 1;
    }
}
