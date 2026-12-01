package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.InterfaceC8633j;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zaa extends AbstractSafeParcelable implements InterfaceC8633j {
    public static final Parcelable.Creator<zaa> CREATOR = new C10258b();
    final int zaa;
    private int zab;
    private Intent zac;

    public zaa(int i10, int i11, Intent intent) {
        this.zaa = i10;
        this.zab = i11;
        this.zac = intent;
    }

    @Override // com.google.android.gms.common.api.InterfaceC8633j
    public final Status getStatus() {
        return this.zab == 0 ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zaa);
        C17456b.m85393p(parcel, 2, this.zab);
        C17456b.m85401x(parcel, 3, this.zac, i10, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zaa() {
        this(2, 0, null);
    }
}
