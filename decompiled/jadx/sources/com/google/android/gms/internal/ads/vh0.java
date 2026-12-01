package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class vh0 extends BinderC8945ew implements wh0 {
    public vh0() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            mo53458G(interfaceC19071aM92461X);
        } else if (i10 == 2) {
            String string = parcel.readString();
            C8983fw.m49470h(parcel);
            mo53460n(string);
        } else if (i10 == 3) {
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo53459a(zzeVar);
        } else {
            if (i10 != 4) {
                return false;
            }
            vg0 vg0VarM56590a6 = ug0.m56590a6(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            mo53461x1(vg0VarM56590a6);
        }
        parcel2.writeNoException();
        return true;
    }
}
