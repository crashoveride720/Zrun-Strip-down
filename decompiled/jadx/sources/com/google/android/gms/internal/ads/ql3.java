package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ql3 extends BinderC8945ew implements rl3 {
    public ql3() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 2:
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                parcel.readString();
                C8983fw.m49470h(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                C8983fw.m49470h(parcel);
                break;
            case 5:
                parcel.createByteArray();
                C8983fw.m49470h(parcel);
                break;
            case 6:
                parcel.readInt();
                C8983fw.m49470h(parcel);
                break;
            case 7:
                parcel.readInt();
                C8983fw.m49470h(parcel);
                break;
            case 8:
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                C8983fw.m49470h(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
