package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new C8645b0();
    private final boolean zza;
    private final String zzb;
    private final int zzc;
    private final int zzd;
    private final long zze;

    public zzr(boolean z10, String str, int i10, int i11, long j10) {
        this.zza = z10;
        this.zzb = str;
        this.zzc = C8649d0.m45667a(i10) - 1;
        this.zzd = C8727o.m45850a(i11) - 1;
        this.zze = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85384g(parcel, 1, this.zza);
        C17456b.m85402y(parcel, 2, this.zzb, false);
        C17456b.m85393p(parcel, 3, this.zzc);
        C17456b.m85393p(parcel, 4, this.zzd);
        C17456b.m85397t(parcel, 5, this.zze);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final boolean zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final long zzc() {
        return this.zze;
    }

    public final int zzd() {
        return C8649d0.m45667a(this.zzc);
    }

    public final int zze() {
        return C8727o.m45850a(this.zzd);
    }
}
