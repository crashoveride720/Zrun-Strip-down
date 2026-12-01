package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zat;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new C10264h();
    final int zaa;
    final zat zab;

    public zai(int i10, zat zatVar) {
        this.zaa = i10;
        this.zab = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zaa);
        C17456b.m85401x(parcel, 2, this.zab, i10, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
