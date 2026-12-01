package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j70 extends C8908dw implements l70 {
    public j70(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    @Override // com.google.android.gms.internal.ads.l70
    /* JADX INFO: renamed from: k */
    public final String mo46854k() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.l70
    /* JADX INFO: renamed from: p */
    public final List mo46855p() throws RemoteException {
        Parcel parcelM48400X = m48400X(3, m48399P());
        ArrayList arrayListM49468f = C8983fw.m49468f(parcelM48400X);
        parcelM48400X.recycle();
        return arrayListM49468f;
    }
}
