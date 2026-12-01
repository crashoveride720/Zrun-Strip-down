package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bi0 extends BinderC8945ew implements ci0 {
    public bi0() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            ah0 ah0VarM58697a6 = zg0.m58697a6(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            mo47792u5(ah0VarM58697a6);
        } else if (i10 == 2) {
            String string = parcel.readString();
            C8983fw.m49470h(parcel);
            mo47791n(string);
        } else {
            if (i10 != 3) {
                return false;
            }
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo46268a(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
