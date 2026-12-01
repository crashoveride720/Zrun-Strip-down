package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8673d0 implements Parcelable.Creator<zav> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zav createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        IBinder iBinderM85336A = null;
        ConnectionResult connectionResult = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                iBinderM85336A = C17455a.m85336A(parcel, iM85370z);
            } else if (iM85366v == 3) {
                connectionResult = (ConnectionResult) C17455a.m85359o(parcel, iM85370z, ConnectionResult.CREATOR);
            } else if (iM85366v == 4) {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            } else if (iM85366v != 5) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                zM85367w2 = C17455a.m85367w(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zav(iM85337B, iBinderM85336A, connectionResult, zM85367w, zM85367w2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zav[] newArray(int i10) {
        return new zav[i10];
    }
}
