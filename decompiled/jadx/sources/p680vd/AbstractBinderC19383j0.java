package p680vd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.j0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19383j0 extends BinderC8945ew implements InterfaceC19389k0 {
    public AbstractBinderC19383j0() {
        super("com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            mo52278k();
        } else {
            if (i10 != 2) {
                return false;
            }
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo52277d5(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
