package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.List;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcbo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcbo> CREATOR = new ll0();
    public final boolean zza;
    public final List zzb;

    public zzcbo(boolean z10, List list) {
        this.zza = z10;
        this.zzb = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        boolean z10 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85384g(parcel, 2, z10);
        C17456b.m85371A(parcel, 3, this.zzb, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzcbo() {
        this(false, Collections.EMPTY_LIST);
    }
}
