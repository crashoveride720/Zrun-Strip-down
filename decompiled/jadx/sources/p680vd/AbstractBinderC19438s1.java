package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzez;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.mg0;

/* JADX INFO: renamed from: vd.s1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19438s1 extends BinderC8945ew implements InterfaceC19444t1 {
    public AbstractBinderC19438s1() {
        super("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    public static InterfaceC19444t1 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19444t1 ? (InterfaceC19444t1) iInterfaceQueryLocalInterface : new C19432r1(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            zzez liteSdkVersion = getLiteSdkVersion();
            parcel2.writeNoException();
            C8983fw.m49466d(parcel2, liteSdkVersion);
        } else {
            if (i10 != 2) {
                return false;
            }
            mg0 adapterCreator = getAdapterCreator();
            parcel2.writeNoException();
            C8983fw.m49467e(parcel2, adapterCreator);
        }
        return true;
    }
}
