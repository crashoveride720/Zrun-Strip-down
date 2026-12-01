package p680vd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;

/* JADX INFO: renamed from: vd.d0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19347d0 extends BinderC8945ew implements InterfaceC19353e0 {
    public AbstractBinderC19347d0() {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        mo93476k();
        parcel2.writeNoException();
        return true;
    }
}
