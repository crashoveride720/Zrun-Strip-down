package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p680vd.C19393k4;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzft extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzft> CREATOR = new C19393k4();
    public final String zza;

    public zzft(String str) {
        this.zza = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 15, str, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
