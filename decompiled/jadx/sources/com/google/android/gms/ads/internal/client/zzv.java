package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p680vd.C19483z4;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new C19483z4();
    public final String zza;
    public long zzb;
    public zze zzc;
    public final Bundle zzd;
    public final String zze;
    public final String zzf;
    public final String zzg;
    public final String zzh;

    public zzv(String str, long j10, zze zzeVar, Bundle bundle, String str2, String str3, String str4, String str5) {
        this.zza = str;
        this.zzb = j10;
        this.zzc = zzeVar;
        this.zzd = bundle;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = str4;
        this.zzh = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85397t(parcel, 2, this.zzb);
        C17456b.m85401x(parcel, 3, this.zzc, i10, false);
        C17456b.m85386i(parcel, 4, this.zzd, false);
        C17456b.m85402y(parcel, 5, this.zze, false);
        C17456b.m85402y(parcel, 6, this.zzf, false);
        C17456b.m85402y(parcel, 7, this.zzg, false);
        C17456b.m85402y(parcel, 8, this.zzh, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
