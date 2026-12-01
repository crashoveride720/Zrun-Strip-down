package mp;

import p614rp.C18237m;

/* JADX INFO: renamed from: mp.l2 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16305l2<Array> {
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m82342c(AbstractC16305l2 abstractC16305l2, int i10, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: ensureCapacity");
            return;
        }
        if ((i11 & 1) != 0) {
            i10 = abstractC16305l2.mo82162d() + 1;
        }
        abstractC16305l2.mo82161b(i10);
    }

    /* JADX INFO: renamed from: a */
    public abstract Array mo82160a();

    /* JADX INFO: renamed from: b */
    public abstract void mo82161b(int i10);

    /* JADX INFO: renamed from: d */
    public abstract int mo82162d();
}
