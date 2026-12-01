package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgbb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgbb> CREATOR = new zk3();
    public final int zza;
    public final String zzb;
    public final String zzc;

    public zzgbb(int i10, String str, String str2) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85402y(parcel, 2, this.zzb, false);
        C17456b.m85402y(parcel, 3, this.zzc, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzgbb(String str, String str2) {
        this(1, str, str2);
    }
}
