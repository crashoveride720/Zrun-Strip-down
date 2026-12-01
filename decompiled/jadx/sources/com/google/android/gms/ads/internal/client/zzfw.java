package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p515od.C16769v;
import p680vd.C19405m4;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfw> CREATOR = new C19405m4();
    public final boolean zza;
    public final boolean zzb;
    public final boolean zzc;

    public zzfw(C16769v c16769v) {
        this(c16769v.m83942c(), c16769v.m83941b(), c16769v.m83940a());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        boolean z10 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85384g(parcel, 2, z10);
        C17456b.m85384g(parcel, 3, this.zzb);
        C17456b.m85384g(parcel, 4, this.zzc);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzfw(boolean z10, boolean z11, boolean z12) {
        this.zza = z10;
        this.zzb = z11;
        this.zzc = z12;
    }
}
