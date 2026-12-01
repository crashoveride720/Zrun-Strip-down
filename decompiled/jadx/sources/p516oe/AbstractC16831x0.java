package p516oe;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: oe.x0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC16831x0 {

    /* JADX INFO: renamed from: a */
    public final int f87201a;

    public AbstractC16831x0(int i10) {
        this.f87201a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static /* bridge */ /* synthetic */ Status m84133e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo84128a(Status status);

    /* JADX INFO: renamed from: b */
    public abstract void mo84129b(Exception exc);

    /* JADX INFO: renamed from: c */
    public abstract void mo84130c(C16775a0<?> c16775a0) throws DeadObjectException;

    /* JADX INFO: renamed from: d */
    public abstract void mo84132d(C16816q c16816q, boolean z10);
}
