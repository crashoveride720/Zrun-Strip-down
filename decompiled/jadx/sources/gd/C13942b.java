package gd;

import java.util.Collections;
import java.util.List;
import p456ld.C15678a;
import p755yc.C20609b;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: gd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13942b implements InterfaceC20613f {

    /* JADX INFO: renamed from: b */
    public static final C13942b f77344b = new C13942b();

    /* JADX INFO: renamed from: a */
    public final List<C20609b> f77345a;

    public C13942b(C20609b c20609b) {
        this.f77345a = Collections.singletonList(c20609b);
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: a */
    public int mo841a(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: b */
    public List<C20609b> mo842b(long j10) {
        return j10 >= 0 ? this.f77345a : Collections.EMPTY_LIST;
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

    public C13942b() {
        this.f77345a = Collections.EMPTY_LIST;
    }
}
