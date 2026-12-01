package p453l7;

import java.util.List;
import p572q7.C17619d;
import p697w7.C19677a;

/* JADX INFO: renamed from: l7.e */
/* JADX INFO: loaded from: classes.dex */
public class C15641e extends AbstractC15643g<C17619d> {

    /* JADX INFO: renamed from: i */
    public final C17619d f83669i;

    public C15641e(List<C19677a<C17619d>> list) {
        super(list);
        int iMax = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            C17619d c17619d = list.get(i10).f98313b;
            if (c17619d != null) {
                iMax = Math.max(iMax, c17619d.m86037f());
            }
        }
        this.f83669i = new C17619d(new float[iMax], new int[iMax]);
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C17619d mo80258i(C19677a<C17619d> c19677a, float f10) {
        this.f83669i.m86038g(c19677a.f98313b, c19677a.f98314c, f10);
        return this.f83669i;
    }
}
