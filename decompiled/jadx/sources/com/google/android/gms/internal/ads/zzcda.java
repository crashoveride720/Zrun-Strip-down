package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcda extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcda> CREATOR = new um0();
    public final zzm zza;
    public final String zzb;

    public zzcda(zzm zzmVar, String str) {
        this.zza = zzmVar;
        this.zzb = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        zzm zzmVar = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85401x(parcel, 2, zzmVar, i10, false);
        C17456b.m85402y(parcel, 3, this.zzb, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
