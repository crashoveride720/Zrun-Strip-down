package p742y;

import android.graphics.Matrix;
import p022b0.C1434w2;
import p038c0.C2074h;

/* JADX INFO: renamed from: y.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20291e1 implements InterfaceC20358y0 {
    /* JADX INFO: renamed from: d */
    public static InterfaceC20358y0 m95762d(C1434w2 c1434w2, long j10, int i10, Matrix matrix) {
        return new C20297g(c1434w2, j10, i10, matrix);
    }

    @Override // p742y.InterfaceC20358y0
    /* JADX INFO: renamed from: a */
    public void mo166a(C2074h.b bVar) {
        bVar.m8915m(mo168c());
    }

    @Override // p742y.InterfaceC20358y0
    /* JADX INFO: renamed from: b */
    public abstract C1434w2 mo167b();

    @Override // p742y.InterfaceC20358y0
    /* JADX INFO: renamed from: c */
    public abstract int mo168c();

    /* JADX INFO: renamed from: e */
    public abstract Matrix mo95763e();

    @Override // p742y.InterfaceC20358y0
    public abstract long getTimestamp();
}
