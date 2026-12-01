package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.i1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19378i1 extends BinderC8945ew implements InterfaceC19384j1 {
    public AbstractBinderC19378i1() {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
    }

    /* JADX INFO: renamed from: a6 */
    public static InterfaceC19384j1 m93558a6(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19384j1 ? (InterfaceC19384j1) iInterfaceQueryLocalInterface : new C19372h1(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        C8983fw.m49470h(parcel);
        mo49476f5(string, string2);
        parcel2.writeNoException();
        return true;
    }
}
