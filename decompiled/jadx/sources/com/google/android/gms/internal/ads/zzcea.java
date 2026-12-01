package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p457le.C15722e;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcea extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcea> CREATOR = new tn0();
    public final String zza;
    public final String zzb;

    public zzcea(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85402y(parcel, 2, this.zzb, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzcea(C15722e c15722e) {
        throw null;
    }
}
