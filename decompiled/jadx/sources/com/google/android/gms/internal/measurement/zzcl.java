package com.google.android.gms.internal.measurement;

import af.C0206a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = new C0206a();
    public final long zza;
    public final long zzb;
    public final boolean zzc;
    public final String zzd;
    public final String zze;
    public final String zzf;
    public final Bundle zzg;
    public final String zzh;

    public zzcl(long j10, long j11, boolean z10, String str, String str2, String str3, Bundle bundle, String str4) {
        this.zza = j10;
        this.zzb = j11;
        this.zzc = z10;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = bundle;
        this.zzh = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85397t(parcel, 1, this.zza);
        C17456b.m85397t(parcel, 2, this.zzb);
        C17456b.m85384g(parcel, 3, this.zzc);
        C17456b.m85402y(parcel, 4, this.zzd, false);
        C17456b.m85402y(parcel, 5, this.zze, false);
        C17456b.m85402y(parcel, 6, this.zzf, false);
        C17456b.m85386i(parcel, 7, this.zzg, false);
        C17456b.m85402y(parcel, 8, this.zzh, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
