package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bd0 extends C8908dw implements ed0 {
    public bd0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.initialization.IInitializationCallback");
    }

    @Override // com.google.android.gms.internal.ads.ed0
    /* JADX INFO: renamed from: A4 */
    public final void mo46918A4(List list) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeTypedList(list);
        m48402z0(1, parcelM48399P);
    }
}
