package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.InterfaceC8633j;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zag extends AbstractSafeParcelable implements InterfaceC8633j {
    public static final Parcelable.Creator<zag> CREATOR = new C10263g();
    private final List<String> zaa;
    private final String zab;

    public zag(List<String> list, String str) {
        this.zaa = list;
        this.zab = str;
    }

    @Override // com.google.android.gms.common.api.InterfaceC8633j
    public final Status getStatus() {
        return this.zab != null ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85371A(parcel, 1, this.zaa, false);
        C17456b.m85402y(parcel, 2, this.zab, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
