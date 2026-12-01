package p554p7;

import android.graphics.PointF;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15646j;
import p453l7.C15647k;
import p697w7.C19677a;

/* JADX INFO: renamed from: p7.e */
/* JADX INFO: loaded from: classes.dex */
public class C17404e implements InterfaceC17414o<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final List<C19677a<PointF>> f88922a;

    public C17404e(List<C19677a<PointF>> list) {
        this.f88922a = list;
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: a */
    public AbstractC15637a<PointF, PointF> mo85148a() {
        boolean zM94143i = this.f88922a.get(0).m94143i();
        List<C19677a<PointF>> list = this.f88922a;
        return zM94143i ? new C15647k(list) : new C15646j(list);
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: b */
    public List<C19677a<PointF>> mo85149b() {
        return this.f88922a;
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: c */
    public boolean mo85150c() {
        return this.f88922a.size() == 1 && this.f88922a.get(0).m94143i();
    }
}
