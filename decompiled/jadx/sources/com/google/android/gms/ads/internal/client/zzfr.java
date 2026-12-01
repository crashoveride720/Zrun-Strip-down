package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p515od.C16765r;
import p680vd.C19387j4;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfr> CREATOR = new C19387j4();
    public final int zza;
    public final int zzb;

    public zzfr(C16765r c16765r) {
        this.zza = c16765r.m83922c();
        this.zzb = c16765r.m83923d();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85393p(parcel, 2, this.zzb);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzfr(int i10, int i11) {
        this.zza = i10;
        this.zzb = i11;
    }
}
