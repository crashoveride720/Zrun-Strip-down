package com.google.android.gms.ads.internal.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.ads.w63;
import com.google.android.gms.internal.ads.y64;
import p781zd.C21134a0;
import p781zd.C21142c0;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzba extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzba> CREATOR = new C21142c0();
    public final String zza;
    public final int zzb;

    public zzba(String str, int i10) {
        this.zza = str == null ? "" : str;
        this.zzb = i10;
    }

    public static zzba zza(Throwable th2) {
        zze zzeVarM57258a = w63.m57258a(th2);
        return new zzba(y64.m58147c(th2.getMessage()) ? zzeVarM57258a.zzb : th2.getMessage(), zzeVarM57258a.zza);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85393p(parcel, 2, this.zzb);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final C21134a0 zzb() {
        return new C21134a0(this.zza, this.zzb);
    }
}
