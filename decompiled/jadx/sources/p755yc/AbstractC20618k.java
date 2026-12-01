package p755yc;

import java.util.List;
import p456ld.C15678a;
import p701wb.AbstractC19693h;

/* JADX INFO: renamed from: yc.k */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC20618k extends AbstractC19693h implements InterfaceC20613f {

    /* JADX INFO: renamed from: d */
    public InterfaceC20613f f101436d;

    /* JADX INFO: renamed from: e */
    public long f101437e;

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: a */
    public int mo841a(long j10) {
        return ((InterfaceC20613f) C15678a.m80393e(this.f101436d)).mo841a(j10 - this.f101437e);
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: b */
    public List<C20609b> mo842b(long j10) {
        return ((InterfaceC20613f) C15678a.m80393e(this.f101436d)).mo842b(j10 - this.f101437e);
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: c */
    public long mo843c(int i10) {
        return ((InterfaceC20613f) C15678a.m80393e(this.f101436d)).mo843c(i10) + this.f101437e;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: d */
    public int mo844d() {
        return ((InterfaceC20613f) C15678a.m80393e(this.f101436d)).mo844d();
    }

    @Override // p701wb.AbstractC19686a
    /* JADX INFO: renamed from: f */
    public void mo76911f() {
        super.mo76911f();
        this.f101436d = null;
    }

    /* JADX INFO: renamed from: s */
    public void m97193s(long j10, InterfaceC20613f interfaceC20613f, long j11) {
        this.f98379b = j10;
        this.f101436d = interfaceC20613f;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f101437e = j10;
    }
}
