package p516oe;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import p306ef.C13351j;

/* JADX INFO: renamed from: oe.w0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16829w0 extends AbstractC16823t0<Boolean> {

    /* JADX INFO: renamed from: c */
    public final C16798i<?> f87198c;

    public C16829w0(C16798i<?> c16798i, C13351j<Boolean> c13351j) {
        super(4, c13351j);
        this.f87198c = c16798i;
    }

    @Override // p516oe.AbstractC16831x0
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ void mo84132d(C16816q c16816q, boolean z10) {
    }

    @Override // p516oe.AbstractC16799i0
    /* JADX INFO: renamed from: f */
    public final boolean mo84083f(C16775a0<?> c16775a0) {
        if (c16775a0.m84001u().get(this.f87198c) == null) {
            return false;
        }
        throw null;
    }

    @Override // p516oe.AbstractC16799i0
    /* JADX INFO: renamed from: g */
    public final Feature[] mo84084g(C16775a0<?> c16775a0) {
        if (c16775a0.m84001u().get(this.f87198c) == null) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p516oe.AbstractC16823t0
    /* JADX INFO: renamed from: h */
    public final void mo84131h(C16775a0<?> c16775a0) throws RemoteException {
        if (c16775a0.m84001u().remove(this.f87198c) == null) {
            this.f87191b.m71780e((T) Boolean.FALSE);
        } else {
            c16775a0.m84000s();
            throw null;
        }
    }
}
