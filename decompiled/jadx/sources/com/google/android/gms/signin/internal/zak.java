package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new C10265i();
    final int zaa;
    private final ConnectionResult zab;
    private final zav zac;

    public zak(int i10, ConnectionResult connectionResult, zav zavVar) {
        this.zaa = i10;
        this.zab = connectionResult;
        this.zac = zavVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zaa);
        C17456b.m85401x(parcel, 2, this.zab, i10, false);
        C17456b.m85401x(parcel, 3, this.zac, i10, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final ConnectionResult zaa() {
        return this.zab;
    }

    public final zav zab() {
        return this.zac;
    }
}
