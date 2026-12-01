package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.x2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19469x2 extends BinderC8945ew implements InterfaceC19475y2 {
    public AbstractBinderC19469x2() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    /* JADX INFO: renamed from: a6 */
    public static InterfaceC19475y2 m93632a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19475y2 ? (InterfaceC19475y2) iInterfaceQueryLocalInterface : new C19463w2(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        InterfaceC19337b3 c19481z2;
        switch (i10) {
            case 1:
                mo46985i();
                parcel2.writeNoException();
                return true;
            case 2:
                mo46973G0();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zM49463a = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo46982U0(zM49463a);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean zMo46974H0 = mo46974H0();
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeInt(zMo46974H0 ? 1 : 0);
                return true;
            case 5:
                int iMo46977L0 = mo46977L0();
                parcel2.writeNoException();
                parcel2.writeInt(iMo46977L0);
                return true;
            case 6:
                float fMo46975I0 = mo46975I0();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo46975I0);
                return true;
            case 7:
                float fMo46976J0 = mo46976J0();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo46976J0);
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    c19481z2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
                    c19481z2 = iInterfaceQueryLocalInterface instanceof InterfaceC19337b3 ? (InterfaceC19337b3) iInterfaceQueryLocalInterface : new C19481z2(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo46983W2(c19481z2);
                parcel2.writeNoException();
                return true;
            case 9:
                float fMo46978M0 = mo46978M0();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo46978M0);
                return true;
            case 10:
                boolean zMo46980O0 = mo46980O0();
                parcel2.writeNoException();
                ClassLoader classLoader2 = C8983fw.f47756a;
                parcel2.writeInt(zMo46980O0 ? 1 : 0);
                return true;
            case 11:
                InterfaceC19337b3 interfaceC19337b3Mo46981P0 = mo46981P0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19337b3Mo46981P0);
                return true;
            case 12:
                boolean zMo46984g = mo46984g();
                parcel2.writeNoException();
                ClassLoader classLoader3 = C8983fw.f47756a;
                parcel2.writeInt(zMo46984g ? 1 : 0);
                return true;
            case 13:
                mo46979N0();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
