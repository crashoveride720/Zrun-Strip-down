package p730xe;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.appset.zzc;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: xe.e */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC20140e extends BinderC20137b implements InterfaceC20141f {
    public AbstractBinderC20140e() {
        super("com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // p730xe.BinderC20137b
    /* JADX INFO: renamed from: P */
    public final boolean mo95339P(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        mo95343p2((Status) C20138c.m95340a(parcel, Status.CREATOR), (zzc) C20138c.m95340a(parcel, zzc.CREATOR));
        return true;
    }
}
