package p516oe;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.Status;
import p306ef.C13351j;
import p490n6.C16412h0;

/* JADX INFO: renamed from: oe.v0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16827v0<ResultT> extends AbstractC16799i0 {

    /* JADX INFO: renamed from: b */
    public final AbstractC16810n<C8623a.b, ResultT> f87194b;

    /* JADX INFO: renamed from: c */
    public final C13351j<ResultT> f87195c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16808m f87196d;

    public C16827v0(int i10, AbstractC16810n<C8623a.b, ResultT> abstractC16810n, C13351j<ResultT> c13351j, InterfaceC16808m interfaceC16808m) {
        super(i10);
        this.f87195c = c13351j;
        this.f87194b = abstractC16810n;
        this.f87196d = interfaceC16808m;
        if (i10 == 2 && abstractC16810n.m84103c()) {
            C16412h0.m82600a("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // p516oe.AbstractC16831x0
    /* JADX INFO: renamed from: a */
    public final void mo84128a(Status status) {
        this.f87195c.m71779d(this.f87196d.mo83960a(status));
    }

    @Override // p516oe.AbstractC16831x0
    /* JADX INFO: renamed from: b */
    public final void mo84129b(Exception exc) {
        this.f87195c.m71779d(exc);
    }

    @Override // p516oe.AbstractC16831x0
    /* JADX INFO: renamed from: c */
    public final void mo84130c(C16775a0<?> c16775a0) throws DeadObjectException {
        try {
            this.f87194b.mo84102b(c16775a0.m84000s(), this.f87195c);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            mo84128a(AbstractC16831x0.m84133e(e11));
        } catch (RuntimeException e12) {
            this.f87195c.m71779d(e12);
        }
    }

    @Override // p516oe.AbstractC16831x0
    /* JADX INFO: renamed from: d */
    public final void mo84132d(C16816q c16816q, boolean z10) {
        c16816q.m84114b(this.f87195c, z10);
    }

    @Override // p516oe.AbstractC16799i0
    /* JADX INFO: renamed from: f */
    public final boolean mo84083f(C16775a0<?> c16775a0) {
        return this.f87194b.m84103c();
    }

    @Override // p516oe.AbstractC16799i0
    /* JADX INFO: renamed from: g */
    public final Feature[] mo84084g(C16775a0<?> c16775a0) {
        return this.f87194b.m84105e();
    }
}
