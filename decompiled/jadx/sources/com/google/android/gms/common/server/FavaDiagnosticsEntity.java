package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new C8732a();
    final int zaa;
    public final String zab;
    public final int zac;

    public FavaDiagnosticsEntity(String str, int i10) {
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

    public FavaDiagnosticsEntity(int i10, String str, int i11) {
        this.zaa = i10;
        this.zab = str;
        this.zac = i11;
    }
}
