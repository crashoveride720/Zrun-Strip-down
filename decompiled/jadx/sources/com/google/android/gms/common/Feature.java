package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C8688j;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new C8726n();
    private final String zza;

    @Deprecated
    private final int zzb;
    private final long zzc;
    private final boolean zzd;

    public Feature(String str, int i10, long j10, boolean z10) {
        this.zza = str;
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = z10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (C8688j.m45785a(getName(), feature.getName()) && getVersion() == feature.getVersion() && getIsFullyRolledOut() == feature.getIsFullyRolledOut()) {
                return true;
            }
        }
        return false;
    }

    public boolean getIsFullyRolledOut() {
        return this.zzd;
    }

    public String getName() {
        return this.zza;
    }

    public long getVersion() {
        long j10 = this.zzc;
        return j10 == -1 ? this.zzb : j10;
    }

    public final int hashCode() {
        return C8688j.m45786b(getName(), Long.valueOf(getVersion()), Boolean.valueOf(getIsFullyRolledOut()));
    }

    public final String toString() {
        C8688j.a aVarM45787c = C8688j.m45787c(this);
        aVarM45787c.m45788a("name", getName());
        aVarM45787c.m45788a("version", Long.valueOf(getVersion()));
        aVarM45787c.m45788a("is_fully_rolled_out", Boolean.valueOf(getIsFullyRolledOut()));
        return aVarM45787c.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, getName(), false);
        C17456b.m85393p(parcel, 2, this.zzb);
        C17456b.m85397t(parcel, 3, getVersion());
        C17456b.m85384g(parcel, 4, getIsFullyRolledOut());
        C17456b.m85379b(parcel, iM85378a);
    }

    public Feature(String str, int i10, long j10) {
        this(str, i10, j10, false);
    }

    public Feature(String str, long j10) {
        this(str, -1, j10, false);
    }

    public Feature(String str, long j10, boolean z10) {
        this(str, -1, j10, z10);
    }
}
