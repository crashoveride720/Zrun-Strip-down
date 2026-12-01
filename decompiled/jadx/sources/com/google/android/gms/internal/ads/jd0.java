package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class jd0 extends BinderC8945ew implements kd0 {
    public jd0() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        nd0 ld0Var;
        if (i10 == 3) {
            InterfaceC19475y2 interfaceC19475y2Mo51776p = mo51776p();
            parcel2.writeNoException();
            C8983fw.m49467e(parcel2, interfaceC19475y2Mo51776p);
            return true;
        }
        if (i10 == 4) {
            zzc();
            parcel2.writeNoException();
            return true;
        }
        if (i10 == 5) {
            InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                ld0Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                ld0Var = iInterfaceQueryLocalInterface instanceof nd0 ? (nd0) iInterfaceQueryLocalInterface : new ld0(strongBinder);
            }
            C8983fw.m49470h(parcel);
            mo51775j1(interfaceC19071aM92461X, ld0Var);
            parcel2.writeNoException();
            return true;
        }
        if (i10 == 6) {
            InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            mo51773G(interfaceC19071aM92461X2);
            parcel2.writeNoException();
            return true;
        }
        if (i10 != 7) {
            return false;
        }
        q70 q70VarMo51774G0 = mo51774G0();
        parcel2.writeNoException();
        C8983fw.m49467e(parcel2, q70VarMo51774G0);
        return true;
    }
}
