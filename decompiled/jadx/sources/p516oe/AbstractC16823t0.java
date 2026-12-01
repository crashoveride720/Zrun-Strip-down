package p516oe;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.C8624b;
import com.google.android.gms.common.api.Status;
import p306ef.C13351j;

/* JADX INFO: renamed from: oe.t0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC16823t0<T> extends AbstractC16799i0 {

    /* JADX INFO: renamed from: b */
    public final C13351j<T> f87191b;

    public AbstractC16823t0(int i10, C13351j<T> c13351j) {
        super(i10);
        this.f87191b = c13351j;
    }

    @Override // p516oe.AbstractC16831x0
    /* JADX INFO: renamed from: a */
    public final void mo84128a(Status status) {
        this.f87191b.m71779d(new C8624b(status));
    }

    @Override // p516oe.AbstractC16831x0
    /* JADX INFO: renamed from: b */
    public final void mo84129b(Exception exc) {
        this.f87191b.m71779d(exc);
    }

    @Override // p516oe.AbstractC16831x0
    /* JADX INFO: renamed from: c */
    public final void mo84130c(C16775a0<?> c16775a0) throws DeadObjectException {
        try {
            mo84131h(c16775a0);
        } catch (DeadObjectException e10) {
            mo84128a(AbstractC16831x0.m84133e(e10));
            throw e10;
        } catch (RemoteException e11) {
            mo84128a(AbstractC16831x0.m84133e(e11));
        } catch (RuntimeException e12) {
            this.f87191b.m71779d(e12);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo84131h(C16775a0<?> c16775a0) throws RemoteException;
}
