package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class qk0 extends C8908dw implements sk0 {
    public qk0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
    }

    @Override // com.google.android.gms.internal.ads.sk0
    /* JADX INFO: renamed from: l3 */
    public final void mo54720l3(List list) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeTypedList(list);
        m48402z0(1, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sk0
    /* JADX INFO: renamed from: n */
    public final void mo54721n(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        m48402z0(2, parcelM48399P);
    }
}
