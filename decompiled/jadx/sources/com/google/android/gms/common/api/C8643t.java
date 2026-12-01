package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.api.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C8643t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        ConnectionResult connectionResult = null;
        int iM85337B = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 3) {
                pendingIntent = (PendingIntent) C17455a.m85359o(parcel, iM85370z, PendingIntent.CREATOR);
            } else if (iM85366v != 4) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                connectionResult = (ConnectionResult) C17455a.m85359o(parcel, iM85370z, ConnectionResult.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new Status(iM85337B, strM85360p, pendingIntent, connectionResult);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
