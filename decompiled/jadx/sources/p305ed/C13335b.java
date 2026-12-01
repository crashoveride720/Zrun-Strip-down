package p305ed;

import java.util.Collections;
import java.util.List;
import p456ld.C15678a;
import p456ld.C15703m0;
import p755yc.C20609b;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: ed.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13335b implements InterfaceC20613f {

    /* JADX INFO: renamed from: a */
    public final C20609b[] f75143a;

    /* JADX INFO: renamed from: b */
    public final long[] f75144b;

    public C13335b(C20609b[] c20609bArr, long[] jArr) {
        this.f75143a = c20609bArr;
        this.f75144b = jArr;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: a */
    public int mo841a(long j10) {
        int iM80624e = C15703m0.m80624e(this.f75144b, j10, false, false);
        if (iM80624e < this.f75144b.length) {
            return iM80624e;
        }
        return -1;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: b */
    public List<C20609b> mo842b(long j10) {
        C20609b c20609b;
        int iM80632i = C15703m0.m80632i(this.f75144b, j10, true, false);
        return (iM80632i == -1 || (c20609b = this.f75143a[iM80632i]) == C20609b.f101388r) ? Collections.EMPTY_LIST : Collections.singletonList(c20609b);
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: c */
    public long mo843c(int i10) {
        C15678a.m80389a(i10 >= 0);
        C15678a.m80389a(i10 < this.f75144b.length);
        return this.f75144b[i10];
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: d */
    public int mo844d() {
        return this.f75144b.length;
    }
}
