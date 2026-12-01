package p369hd;

import java.util.Collections;
import java.util.List;
import p456ld.C15678a;
import p755yc.C20609b;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: hd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14242b implements InterfaceC20613f {

    /* JADX INFO: renamed from: a */
    public final List<C20609b> f78705a;

    public C14242b(List<C20609b> list) {
        this.f78705a = Collections.unmodifiableList(list);
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: a */
    public int mo841a(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: b */
    public List<C20609b> mo842b(long j10) {
        return j10 >= 0 ? this.f78705a : Collections.EMPTY_LIST;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: c */
    public long mo843c(int i10) {
        C15678a.m80389a(i10 == 0);
        return 0L;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: d */
    public int mo844d() {
        return 1;
    }
}
