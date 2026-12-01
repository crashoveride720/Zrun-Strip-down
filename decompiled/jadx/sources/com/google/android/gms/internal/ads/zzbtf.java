package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbtf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbtf> CREATOR = new id0();
    public final int zza;
    public final int zzb;
    public final String zzc;
    public final int zzd;

    public zzbtf(int i10, int i11, String str, int i12) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = str;
        this.zzd = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zzb;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85402y(parcel, 2, this.zzc, false);
        C17456b.m85393p(parcel, 3, this.zzd);
        C17456b.m85393p(parcel, 1000, this.zza);
        C17456b.m85379b(parcel, iM85378a);
    }
}
