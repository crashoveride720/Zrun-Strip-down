package p680vd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzv;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import java.util.List;

/* JADX INFO: renamed from: vd.u2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19451u2 extends BinderC8945ew implements InterfaceC19457v2 {
    public AbstractBinderC19451u2() {
        super("com.google.android.gms.ads.internal.client.IResponseInfo");
    }

    /* JADX INFO: renamed from: a6 */
    public static InterfaceC19457v2 m93594a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19457v2 ? (InterfaceC19457v2) iInterfaceQueryLocalInterface : new C19445t2(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                String strMo51281i = mo51281i();
                parcel2.writeNoException();
                parcel2.writeString(strMo51281i);
                return true;
            case 2:
                String strMo51273G0 = mo51273G0();
                parcel2.writeNoException();
                parcel2.writeString(strMo51273G0);
                return true;
            case 3:
                List listMo51280e = mo51280e();
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo51280e);
                return true;
            case 4:
                zzv zzvVarMo51274H0 = mo51274H0();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, zzvVarMo51274H0);
                return true;
            case 5:
                Bundle bundleMo51277L0 = mo51277L0();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo51277L0);
                return true;
            case 6:
                String strMo51275I0 = mo51275I0();
                parcel2.writeNoException();
                parcel2.writeString(strMo51275I0);
                return true;
            default:
                return false;
        }
    }
}
