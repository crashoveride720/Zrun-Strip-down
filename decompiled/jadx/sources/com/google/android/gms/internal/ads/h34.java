package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h34 extends BinderC8945ew implements i34 {
    public h34() {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
            C8983fw.m49470h(parcel);
            mo50580y5(bundle);
        } else {
            if (i10 != 2) {
                return false;
            }
            C8983fw.m49463a(parcel);
            C8983fw.m49463a(parcel);
            C8983fw.m49470h(parcel);
        }
        return true;
    }
}
