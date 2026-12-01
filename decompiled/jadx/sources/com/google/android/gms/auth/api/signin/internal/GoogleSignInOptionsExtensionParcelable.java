package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.InterfaceC8610a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new C8618c();
    final int zaa;
    private int zab;
    private Bundle zac;

    public GoogleSignInOptionsExtensionParcelable(InterfaceC8610a interfaceC8610a) {
        this(1, interfaceC8610a.m45580a(), interfaceC8610a.m45581b());
    }

    public int getType() {
        return this.zab;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zaa);
        C17456b.m85393p(parcel, 2, getType());
        C17456b.m85386i(parcel, 3, this.zac, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public GoogleSignInOptionsExtensionParcelable(int i10, int i11, Bundle bundle) {
        this.zaa = i10;
        this.zab = i11;
        this.zac = bundle;
    }
}
