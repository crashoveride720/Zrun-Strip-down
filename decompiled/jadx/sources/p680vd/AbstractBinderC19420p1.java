package p680vd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.p1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19420p1 extends BinderC8945ew implements InterfaceC19426q1 {
    public AbstractBinderC19420p1() {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo93459W5(zzeVar);
        } else if (i10 == 2) {
            mo93462p();
        } else if (i10 == 3) {
            zzc();
        } else if (i10 == 4) {
            mo93461j();
        } else {
            if (i10 != 5) {
                return false;
            }
            mo93460i();
        }
        parcel2.writeNoException();
        return true;
    }
}
