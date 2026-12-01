package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzt;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.n2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19409n2 extends BinderC8945ew implements InterfaceC19415o2 {
    public AbstractBinderC19409n2() {
        super("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    /* JADX INFO: renamed from: a6 */
    public static InterfaceC19415o2 m93561a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19415o2 ? (InterfaceC19415o2) iInterfaceQueryLocalInterface : new C19403m2(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            zzt zztVar = (zzt) C8983fw.m49464b(parcel, zzt.CREATOR);
            C8983fw.m49470h(parcel);
            mo93557p5(zztVar);
            parcel2.writeNoException();
        } else {
            if (i10 != 2) {
                return false;
            }
            boolean zMo93556G0 = mo93556G0();
            parcel2.writeNoException();
            ClassLoader classLoader = C8983fw.f47756a;
            parcel2.writeInt(zMo93556G0 ? 1 : 0);
        }
        return true;
    }
}
