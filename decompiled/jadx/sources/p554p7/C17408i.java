package p554p7;

import android.graphics.PointF;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15650n;
import p697w7.C19677a;

/* JADX INFO: renamed from: p7.i */
/* JADX INFO: loaded from: classes.dex */
public class C17408i implements InterfaceC17414o<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final C17401b f88923a;

    /* JADX INFO: renamed from: b */
    public final C17401b f88924b;

    public C17408i(C17401b c17401b, C17401b c17401b2) {
        this.f88923a = c17401b;
        this.f88924b = c17401b2;
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: a */
    public AbstractC15637a<PointF, PointF> mo85148a() {
        return new C15650n(this.f88923a.mo85148a(), this.f88924b.mo85148a());
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: b */
    public List<C19677a<PointF>> mo85149b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: c */
    public boolean mo85150c() {
        return this.f88923a.mo85150c() && this.f88924b.mo85150c();
    }
}
