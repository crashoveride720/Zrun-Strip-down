package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new C8735c();
    final int zaa;
    final String zab;
    final int zac;

    public zac(String str, int i10) {
        this.zaa = 1;
        this.zab = str;
        this.zac = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zaa);
        C17456b.m85402y(parcel, 2, this.zab, false);
        C17456b.m85393p(parcel, 3, this.zac);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zac(int i10, String str, int i11) {
        this.zaa = i10;
        this.zab = str;
        this.zac = i11;
    }
}
