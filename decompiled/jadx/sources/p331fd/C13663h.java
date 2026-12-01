package p331fd;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p456ld.C15703m0;
import p755yc.C20609b;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: fd.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C13663h implements InterfaceC20613f {

    /* JADX INFO: renamed from: a */
    public final C13659d f76440a;

    /* JADX INFO: renamed from: b */
    public final long[] f76441b;

    /* JADX INFO: renamed from: c */
    public final Map<String, C13662g> f76442c;

    /* JADX INFO: renamed from: d */
    public final Map<String, C13660e> f76443d;

    /* JADX INFO: renamed from: e */
    public final Map<String, String> f76444e;

    public C13663h(C13659d c13659d, Map<String, C13662g> map, Map<String, C13660e> map2, Map<String, String> map3) {
        this.f76440a = c13659d;
        this.f76443d = map2;
        this.f76444e = map3;
        this.f76442c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f76441b = c13659d.m72902j();
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: a */
    public int mo841a(long j10) {
        int iM80624e = C15703m0.m80624e(this.f76441b, j10, false, false);
        if (iM80624e < this.f76441b.length) {
            return iM80624e;
        }
        return -1;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: b */
    public List<C20609b> mo842b(long j10) {
        return this.f76440a.m72900h(j10, this.f76442c, this.f76443d, this.f76444e);
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: c */
    public long mo843c(int i10) {
        return this.f76441b[i10];
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: d */
    public int mo844d() {
        return this.f76441b.length;
    }
}
