package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class r70 extends C8908dw implements t70 {
    public r70(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: G0 */
    public final Map mo48576G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(6, m48399P());
        HashMap mapM49469g = C8983fw.m49469g(parcelM48400X);
        parcelM48400X.recycle();
        return mapM49469g;
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: i */
    public final int mo48577i() throws RemoteException {
        Parcel parcelM48400X = m48400X(5, m48399P());
        int i10 = parcelM48400X.readInt();
        parcelM48400X.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: j */
    public final int mo48578j() throws RemoteException {
        Parcel parcelM48400X = m48400X(4, m48399P());
        int i10 = parcelM48400X.readInt();
        parcelM48400X.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo48579k() throws RemoteException {
        Parcel parcelM48400X = m48400X(1, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: p */
    public final Uri mo48580p() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        Uri uri = (Uri) C8983fw.m49464b(parcelM48400X, Uri.CREATOR);
        parcelM48400X.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final double zzc() throws RemoteException {
        Parcel parcelM48400X = m48400X(3, m48399P());
        double d10 = parcelM48400X.readDouble();
        parcelM48400X.recycle();
        return d10;
    }
}
