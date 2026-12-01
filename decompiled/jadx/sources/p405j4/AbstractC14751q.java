package p405j4;

import java.util.List;
import p618s2.C18339a;
import p631t2.C18598a;
import p692w2.AbstractC19653g;

/* JADX INFO: renamed from: j4.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14751q extends AbstractC19653g implements InterfaceC14745k {

    /* JADX INFO: renamed from: e */
    public InterfaceC14745k f80377e;

    /* JADX INFO: renamed from: f */
    public long f80378f;

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: a */
    public int mo76464a(long j10) {
        return ((InterfaceC14745k) C18598a.m90016e(this.f80377e)).mo76464a(j10 - this.f80378f);
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: b */
    public List<C18339a> mo76465b(long j10) {
        return ((InterfaceC14745k) C18598a.m90016e(this.f80377e)).mo76465b(j10 - this.f80378f);
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: c */
    public long mo76466c(int i10) {
        return ((InterfaceC14745k) C18598a.m90016e(this.f80377e)).mo76466c(i10) + this.f80378f;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: d */
    public int mo76467d() {
        return ((InterfaceC14745k) C18598a.m90016e(this.f80377e)).mo76467d();
    }

    @Override // p692w2.AbstractC19653g, p692w2.AbstractC19647a
    /* JADX INFO: renamed from: f */
    public void mo9047f() {
        super.mo9047f();
        this.f80377e = null;
    }

    /* JADX INFO: renamed from: t */
    public void m76490t(long j10, InterfaceC14745k interfaceC14745k, long j11) {
        this.f98253b = j10;
        this.f80377e = interfaceC14745k;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f80378f = j10;
    }
}
