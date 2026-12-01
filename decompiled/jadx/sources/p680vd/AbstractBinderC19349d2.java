package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;

/* JADX INFO: renamed from: vd.d2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19349d2 extends BinderC8945ew implements InterfaceC19355e2 {
    public AbstractBinderC19349d2() {
        super("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
    }

    /* JADX INFO: renamed from: a6 */
    public static InterfaceC19355e2 m93479a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19355e2 ? (InterfaceC19355e2) iInterfaceQueryLocalInterface : new C19343c2(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            String strMo93478i = mo93478i();
            parcel2.writeNoException();
            parcel2.writeString(strMo93478i);
        } else {
            if (i10 != 2) {
                return false;
            }
            String strMo93477G0 = mo93477G0();
            parcel2.writeNoException();
            parcel2.writeString(strMo93477G0);
        }
        return true;
    }
}
