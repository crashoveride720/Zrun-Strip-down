package p283dd;

import java.util.Collections;
import java.util.List;
import p456ld.C15678a;
import p456ld.C15703m0;
import p755yc.C20609b;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: dd.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C13063d implements InterfaceC20613f {

    /* JADX INFO: renamed from: a */
    public final List<List<C20609b>> f73707a;

    /* JADX INFO: renamed from: b */
    public final List<Long> f73708b;

    public C13063d(List<List<C20609b>> list, List<Long> list2) {
        this.f73707a = list;
        this.f73708b = list2;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: a */
    public int mo841a(long j10) {
        int iM80622d = C15703m0.m80622d(this.f73708b, Long.valueOf(j10), false, false);
        if (iM80622d < this.f73708b.size()) {
            return iM80622d;
        }
        return -1;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: b */
    public List<C20609b> mo842b(long j10) {
        int iM80626f = C15703m0.m80626f(this.f73708b, Long.valueOf(j10), true, false);
        return iM80626f == -1 ? Collections.EMPTY_LIST : this.f73707a.get(iM80626f);
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: c */
    public long mo843c(int i10) {
        C15678a.m80389a(i10 >= 0);
        C15678a.m80389a(i10 < this.f73708b.size());
        return this.f73708b.get(i10).longValue();
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: d */
    public int mo844d() {
        return this.f73708b.size();
    }
}
