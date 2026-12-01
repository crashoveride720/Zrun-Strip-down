package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class kp0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        String strM85360p2 = null;
        zzr zzrVar = null;
        zzm zzmVar = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 2) {
                strM85360p2 = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 3) {
                zzrVar = (zzr) C17455a.m85359o(parcel, iM85370z, zzr.CREATOR);
            } else if (iM85366v != 4) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                zzmVar = (zzm) C17455a.m85359o(parcel, iM85370z, zzm.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzcfu(strM85360p, strM85360p2, zzrVar, zzmVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzcfu[i10];
    }
}
