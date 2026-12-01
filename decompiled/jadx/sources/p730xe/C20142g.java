package p730xe;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.appset.zza;

/* JADX INFO: renamed from: xe.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C20142g extends C20136a implements IInterface {
    public C20142g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.appset.internal.IAppSetService");
    }

    /* JADX INFO: renamed from: z0 */
    public final void m95344z0(zza zzaVar, InterfaceC20141f interfaceC20141f) throws RemoteException {
        Parcel parcelM95337P = m95337P();
        C20138c.m95341b(parcelM95337P, zzaVar);
        C20138c.m95342c(parcelM95337P, interfaceC20141f);
        m95338X(1, parcelM95337P);
    }
}
