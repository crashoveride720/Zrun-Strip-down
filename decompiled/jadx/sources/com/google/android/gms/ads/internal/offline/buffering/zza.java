package com.google.android.gms.ads.internal.offline.buffering;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p729xd.C20135a;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = new C20135a();
    public final String zza;
    public final String zzb;
    public final String zzc;

    public zza(String str, String str2, String str3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85402y(parcel, 2, this.zzb, false);
        C17456b.m85402y(parcel, 3, this.zzc, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
