package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.signin.internal.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C10258b implements Parcelable.Creator<zaa> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zaa createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        Intent intent = null;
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
                intent = (Intent) C17455a.m85359o(parcel, iM85370z, Intent.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zaa(iM85337B, iM85337B2, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zaa[] newArray(int i10) {
        return new zaa[i10];
    }
}
