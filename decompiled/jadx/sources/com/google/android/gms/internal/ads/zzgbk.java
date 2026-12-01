package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgbk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgbk> CREATOR = new gl3();
    public final int zza;
    public final int zzb;
    public final String zzc;
    public final String zzd;
    public final int zze;

    public zzgbk(int i10, int i11, int i12, String str, String str2) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = str;
        this.zzd = str2;
        this.zze = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85393p(parcel, 2, this.zzb);
        C17456b.m85402y(parcel, 3, this.zzc, false);
        C17456b.m85402y(parcel, 4, this.zzd, false);
        C17456b.m85393p(parcel, 5, this.zze);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzgbk(int i10, EnumC9392qv enumC9392qv, String str, String str2) {
        this(1, 1, enumC9392qv.mo46754k(), str, str2);
    }
}
