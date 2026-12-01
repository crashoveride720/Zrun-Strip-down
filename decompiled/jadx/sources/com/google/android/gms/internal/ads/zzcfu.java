package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcfu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcfu> CREATOR = new kp0();
    public final String zza;
    public final String zzb;

    @Deprecated
    public final zzr zzc;
    public final zzm zzd;

    public zzcfu(String str, String str2, zzr zzrVar, zzm zzmVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzrVar;
        this.zzd = zzmVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85402y(parcel, 2, this.zzb, false);
        C17456b.m85401x(parcel, 3, this.zzc, i10, false);
        C17456b.m85401x(parcel, 4, this.zzd, i10, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
