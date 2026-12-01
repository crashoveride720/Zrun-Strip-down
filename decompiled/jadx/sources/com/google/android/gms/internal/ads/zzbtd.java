package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbtd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbtd> CREATOR = new hd0();
    public final String zza;
    public final Bundle zzb;

    public zzbtd(String str, Bundle bundle) {
        this.zza = str;
        this.zzb = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85386i(parcel, 2, this.zzb, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
