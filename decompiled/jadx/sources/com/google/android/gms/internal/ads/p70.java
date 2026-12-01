package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p70 extends BinderC8945ew implements q70 {
    public p70() {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        y80 y80Var;
        switch (i10) {
            case 2:
                float fMo53611i = mo53611i();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo53611i);
                return true;
            case 3:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                zzf(interfaceC19071aM92461X);
                parcel2.writeNoException();
                return true;
            case 4:
                InterfaceC19071a interfaceC19071aMo53610e = mo53610e();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo53610e);
                return true;
            case 5:
                float fMo53605H0 = mo53605H0();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo53605H0);
                return true;
            case 6:
                float fMo53609L0 = mo53609L0();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo53609L0);
                return true;
            case 7:
                InterfaceC19475y2 interfaceC19475y2Mo53606I0 = mo53606I0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19475y2Mo53606I0);
                return true;
            case 8:
                boolean zMo53607J0 = mo53607J0();
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeInt(zMo53607J0 ? 1 : 0);
                return true;
            case 9:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    y80Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    y80Var = iInterfaceQueryLocalInterface instanceof y80 ? (y80) iInterfaceQueryLocalInterface : new y80(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo53612k4(y80Var);
                parcel2.writeNoException();
                return true;
            case 10:
                boolean zMo53608K0 = mo53608K0();
                parcel2.writeNoException();
                ClassLoader classLoader2 = C8983fw.f47756a;
                parcel2.writeInt(zMo53608K0 ? 1 : 0);
                return true;
            default:
                return false;
        }
    }
}
