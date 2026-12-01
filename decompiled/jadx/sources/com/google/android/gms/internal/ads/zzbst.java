package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbst extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbst> CREATOR = new xc0();
    public final String zza;
    public final boolean zzb;
    public final int zzc;
    public final String zzd;

    public zzbst(String str, boolean z10, int i10, String str2) {
        this.zza = str;
        this.zzb = z10;
        this.zzc = i10;
        this.zzd = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85384g(parcel, 2, this.zzb);
        C17456b.m85393p(parcel, 3, this.zzc);
        C17456b.m85402y(parcel, 4, this.zzd, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
