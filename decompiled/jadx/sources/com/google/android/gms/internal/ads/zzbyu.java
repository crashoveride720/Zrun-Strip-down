package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import p515od.C16767t;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbyu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbyu> CREATOR = new xi0();
    public final int zza;
    public final int zzb;
    public final int zzc;

    public zzbyu(int i10, int i11, int i12) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
    }

    public static zzbyu zza(C16767t c16767t) {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzbyu)) {
            zzbyu zzbyuVar = (zzbyu) obj;
            if (zzbyuVar.zzc == this.zzc && zzbyuVar.zzb == this.zzb && zzbyuVar.zza == this.zza) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.zza, this.zzb, this.zzc});
    }

    public final String toString() {
        int i10 = this.zza;
        int length = String.valueOf(i10).length();
        int i11 = this.zzb;
        int length2 = String.valueOf(i11).length();
        int i12 = this.zzc;
        StringBuilder sb2 = new StringBuilder(length + 1 + length2 + 1 + String.valueOf(i12).length());
        sb2.append(i10);
        sb2.append(".");
        sb2.append(i11);
        sb2.append(".");
        sb2.append(i12);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85393p(parcel, 2, this.zzb);
        C17456b.m85393p(parcel, 3, this.zzc);
        C17456b.m85379b(parcel, iM85378a);
    }
}
