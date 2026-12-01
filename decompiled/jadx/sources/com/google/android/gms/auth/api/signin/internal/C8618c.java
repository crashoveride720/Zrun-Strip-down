package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.auth.api.signin.internal.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8618c implements Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GoogleSignInOptionsExtensionParcelable createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        Bundle bundleM85350f = null;
        int iM85337B2 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 3) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                bundleM85350f = C17455a.m85350f(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new GoogleSignInOptionsExtensionParcelable(iM85337B, iM85337B2, bundleM85350f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInOptionsExtensionParcelable[] newArray(int i10) {
        return new GoogleSignInOptionsExtensionParcelable[i10];
    }
}
