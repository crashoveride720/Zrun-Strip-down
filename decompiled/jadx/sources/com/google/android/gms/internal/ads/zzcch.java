package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcch extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcch> CREATOR = new bm0();
    public final Bundle zza;
    public final VersionInfoParcel zzb;
    public final ApplicationInfo zzc;
    public final String zzd;
    public final List zze;
    public final PackageInfo zzf;
    public final String zzg;
    public final String zzh;
    public zzfof zzi;
    public String zzj;
    public final boolean zzk;
    public final boolean zzl;
    public final Bundle zzm;

    public zzcch(Bundle bundle, VersionInfoParcel versionInfoParcel, ApplicationInfo applicationInfo, String str, List list, PackageInfo packageInfo, String str2, String str3, zzfof zzfofVar, String str4, boolean z10, boolean z11, Bundle bundle2) {
        this.zza = bundle;
        this.zzb = versionInfoParcel;
        this.zzd = str;
        this.zzc = applicationInfo;
        this.zze = list;
        this.zzf = packageInfo;
        this.zzg = str2;
        this.zzh = str3;
        this.zzi = zzfofVar;
        this.zzj = str4;
        this.zzk = z10;
        this.zzl = z11;
        this.zzm = bundle2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Bundle bundle = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85386i(parcel, 1, bundle, false);
        C17456b.m85401x(parcel, 2, this.zzb, i10, false);
        C17456b.m85401x(parcel, 3, this.zzc, i10, false);
        C17456b.m85402y(parcel, 4, this.zzd, false);
        C17456b.m85371A(parcel, 5, this.zze, false);
        C17456b.m85401x(parcel, 6, this.zzf, i10, false);
        C17456b.m85402y(parcel, 7, this.zzg, false);
        C17456b.m85402y(parcel, 9, this.zzh, false);
        C17456b.m85401x(parcel, 10, this.zzi, i10, false);
        C17456b.m85402y(parcel, 11, this.zzj, false);
        C17456b.m85384g(parcel, 12, this.zzk);
        C17456b.m85384g(parcel, 13, this.zzl);
        C17456b.m85386i(parcel, 14, this.zzm, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
