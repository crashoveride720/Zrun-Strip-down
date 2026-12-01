package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C8725m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        PendingIntent pendingIntent = null;
        String strM85360p = null;
        Integer numM85338C = null;
        int iM85337B = 0;
        int iM85337B2 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 3) {
                pendingIntent = (PendingIntent) C17455a.m85359o(parcel, iM85370z, PendingIntent.CREATOR);
            } else if (iM85366v == 4) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v != 5) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                numM85338C = C17455a.m85338C(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new ConnectionResult(iM85337B, iM85337B2, pendingIntent, strM85360p, numM85338C);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ConnectionResult[i10];
    }
}
