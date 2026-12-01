package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgay extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgay> CREATOR = new wk3();
    public final int zza;
    public final byte[] zzb;

    public zzgay(int i10, byte[] bArr) {
        this.zza = i10;
        this.zzb = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85387j(parcel, 2, this.zzb, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzgay(byte[] bArr) {
        this(1, bArr);
    }
}
