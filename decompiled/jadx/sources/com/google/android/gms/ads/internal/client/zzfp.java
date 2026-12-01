package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;
import p680vd.C19381i4;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfp> CREATOR = new C19381i4();
    public final String zza;
    public final int zzb;
    public final zzm zzc;
    public final int zzd;
    public final boolean zze;

    public zzfp(String str, int i10, zzm zzmVar, int i11, boolean z10) {
        this.zza = str;
        this.zzb = i10;
        this.zzc = zzmVar;
        this.zzd = i11;
        this.zze = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzfp) {
            zzfp zzfpVar = (zzfp) obj;
            if (this.zza.equals(zzfpVar.zza) && this.zzb == zzfpVar.zzb && this.zzc.zza(zzfpVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(this.zzb), this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85393p(parcel, 2, this.zzb);
        C17456b.m85401x(parcel, 3, this.zzc, i10, false);
        C17456b.m85393p(parcel, 4, this.zzd);
        C17456b.m85384g(parcel, 5, this.zze);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final zzfp zza(int i10) {
        if (i10 <= 0) {
            i10 = this.zzd;
        }
        zzm zzmVar = this.zzc;
        int i11 = this.zzb;
        return new zzfp(this.zza, i11, zzmVar, i10, this.zze);
    }
}
