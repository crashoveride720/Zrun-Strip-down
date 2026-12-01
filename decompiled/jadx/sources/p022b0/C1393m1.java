package p022b0;

import android.util.Size;
import android.view.Surface;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: b0.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1393m1 extends AbstractC1440y0 {

    /* JADX INFO: renamed from: o */
    public final Surface f6411o;

    public C1393m1(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f6411o = surface;
    }

    @Override // p022b0.AbstractC1440y0
    /* JADX INFO: renamed from: o */
    public InterfaceFutureC16850n<Surface> mo7406o() {
        return C13238n.m71009p(this.f6411o);
    }

    public C1393m1(Surface surface) {
        this.f6411o = surface;
    }
}
