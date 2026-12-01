package com.google.android.gms.ads.internal.client;

import ae.C0196p;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p680vd.C19453u4;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new C19453u4();
    public final long zzA;
    public final int zzB;
    public final Bundle zzC = new Bundle();
    public final int zza;

    @Deprecated
    public final long zzb;
    public final Bundle zzc;

    @Deprecated
    public final int zzd;
    public final List zze;
    public final boolean zzf;
    public final int zzg;
    public final boolean zzh;
    public final String zzi;

    @Deprecated
    public final zzft zzj;
    public final Location zzk;
    public final String zzl;
    public final Bundle zzm;
    public final Bundle zzn;
    public final List zzo;
    public final String zzp;
    public final String zzq;

    @Deprecated
    public final boolean zzr;
    public final zzc zzs;
    public final int zzt;
    public final String zzu;
    public final List zzv;
    public final int zzw;
    public final String zzx;
    public final int zzy;
    public final long zzz;

    public zzm(int i10, long j10, Bundle bundle, int i11, List list, boolean z10, int i12, boolean z11, String str, zzft zzftVar, Location location, String str2, Bundle bundle2, Bundle bundle3, List list2, String str3, String str4, boolean z12, zzc zzcVar, int i13, String str5, List list3, int i14, String str6, int i15, long j11, long j12, int i16) {
        this.zza = i10;
        this.zzb = j10;
        this.zzc = bundle == null ? new Bundle() : bundle;
        this.zzd = i11;
        this.zze = list;
        this.zzf = z10;
        this.zzg = i12;
        this.zzh = z11;
        this.zzi = str;
        this.zzj = zzftVar;
        this.zzk = location;
        this.zzl = str2;
        this.zzm = bundle2 == null ? new Bundle() : bundle2;
        this.zzn = bundle3;
        this.zzo = list2;
        this.zzp = str3;
        this.zzq = str4;
        this.zzr = z12;
        this.zzs = zzcVar;
        this.zzt = i13;
        this.zzu = str5;
        this.zzv = list3 == null ? new ArrayList() : list3;
        this.zzw = i14;
        this.zzx = str6;
        this.zzy = i15;
        this.zzz = j11;
        this.zzA = j12;
        this.zzB = i16;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzm) {
            return zza(obj) && this.zzz == ((zzm) obj).zzz;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.zza), Long.valueOf(this.zzb), this.zzc, Integer.valueOf(this.zzd), this.zze, Boolean.valueOf(this.zzf), Integer.valueOf(this.zzg), Boolean.valueOf(this.zzh), this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzp, this.zzq, Boolean.valueOf(this.zzr), Integer.valueOf(this.zzt), this.zzu, this.zzv, Integer.valueOf(this.zzw), this.zzx, Integer.valueOf(this.zzy), Long.valueOf(this.zzz), Long.valueOf(this.zzA), Integer.valueOf(this.zzB));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85397t(parcel, 2, this.zzb);
        C17456b.m85386i(parcel, 3, this.zzc, false);
        C17456b.m85393p(parcel, 4, this.zzd);
        C17456b.m85371A(parcel, 5, this.zze, false);
        C17456b.m85384g(parcel, 6, this.zzf);
        C17456b.m85393p(parcel, 7, this.zzg);
        C17456b.m85384g(parcel, 8, this.zzh);
        C17456b.m85402y(parcel, 9, this.zzi, false);
        C17456b.m85401x(parcel, 10, this.zzj, i10, false);
        C17456b.m85401x(parcel, 11, this.zzk, i10, false);
        C17456b.m85402y(parcel, 12, this.zzl, false);
        C17456b.m85386i(parcel, 13, this.zzm, false);
        C17456b.m85386i(parcel, 14, this.zzn, false);
        C17456b.m85371A(parcel, 15, this.zzo, false);
        C17456b.m85402y(parcel, 16, this.zzp, false);
        C17456b.m85402y(parcel, 17, this.zzq, false);
        C17456b.m85384g(parcel, 18, this.zzr);
        C17456b.m85401x(parcel, 19, this.zzs, i10, false);
        C17456b.m85393p(parcel, 20, this.zzt);
        C17456b.m85402y(parcel, 21, this.zzu, false);
        C17456b.m85371A(parcel, 22, this.zzv, false);
        C17456b.m85393p(parcel, 23, this.zzw);
        C17456b.m85402y(parcel, 24, this.zzx, false);
        C17456b.m85393p(parcel, 25, this.zzy);
        C17456b.m85397t(parcel, 26, this.zzz);
        C17456b.m85397t(parcel, 27, this.zzA);
        C17456b.m85393p(parcel, 28, this.zzB);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final boolean zza(Object obj) {
        if (!(obj instanceof zzm)) {
            return false;
        }
        zzm zzmVar = (zzm) obj;
        return this.zza == zzmVar.zza && this.zzb == zzmVar.zzb && C0196p.m912a(this.zzc, zzmVar.zzc) && this.zzd == zzmVar.zzd && Objects.equals(this.zze, zzmVar.zze) && this.zzf == zzmVar.zzf && this.zzg == zzmVar.zzg && this.zzh == zzmVar.zzh && Objects.equals(this.zzi, zzmVar.zzi) && Objects.equals(this.zzj, zzmVar.zzj) && Objects.equals(this.zzk, zzmVar.zzk) && Objects.equals(this.zzl, zzmVar.zzl) && C0196p.m912a(this.zzm, zzmVar.zzm) && C0196p.m912a(this.zzn, zzmVar.zzn) && Objects.equals(this.zzo, zzmVar.zzo) && Objects.equals(this.zzp, zzmVar.zzp) && Objects.equals(this.zzq, zzmVar.zzq) && this.zzr == zzmVar.zzr && this.zzt == zzmVar.zzt && Objects.equals(this.zzu, zzmVar.zzu) && Objects.equals(this.zzv, zzmVar.zzv) && this.zzw == zzmVar.zzw && Objects.equals(this.zzx, zzmVar.zzx) && this.zzy == zzmVar.zzy && this.zzB == zzmVar.zzB;
    }

    public final boolean zzb() {
        return zzc() || zzd();
    }

    public final boolean zzc() {
        return this.zzc.getBoolean("is_sdk_preload", false);
    }

    public final boolean zzd() {
        return this.zzc.getBoolean("zenith_v2", false);
    }
}
