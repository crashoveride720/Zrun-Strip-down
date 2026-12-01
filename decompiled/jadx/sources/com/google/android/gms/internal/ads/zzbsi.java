package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbsi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbsi> CREATOR = new nc0();
    public final boolean zza;
    public final String zzb;
    public final int zzc;
    public final byte[] zzd;
    public final String[] zze;
    public final String[] zzf;
    public final boolean zzg;
    public final long zzh;

    public zzbsi(boolean z10, String str, int i10, byte[] bArr, String[] strArr, String[] strArr2, boolean z11, long j10) {
        this.zza = z10;
        this.zzb = str;
        this.zzc = i10;
        this.zzd = bArr;
        this.zze = strArr;
        this.zzf = strArr2;
        this.zzg = z11;
        this.zzh = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        boolean z10 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85384g(parcel, 1, z10);
        C17456b.m85402y(parcel, 2, this.zzb, false);
        C17456b.m85393p(parcel, 3, this.zzc);
        C17456b.m85387j(parcel, 4, this.zzd, false);
        C17456b.m85403z(parcel, 5, this.zze, false);
        C17456b.m85403z(parcel, 6, this.zzf, false);
        C17456b.m85384g(parcel, 7, this.zzg);
        C17456b.m85397t(parcel, 8, this.zzh);
        C17456b.m85379b(parcel, iM85378a);
    }
}
