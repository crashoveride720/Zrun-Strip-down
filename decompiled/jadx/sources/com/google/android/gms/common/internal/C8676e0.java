package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8676e0 implements Parcelable.Creator<zax> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zax createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        Scope[] scopeArr = null;
        int iM85337B3 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                iM85337B3 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 3) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 4) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                scopeArr = (Scope[]) C17455a.m85363s(parcel, iM85370z, Scope.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zax(iM85337B, iM85337B3, iM85337B2, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zax[] newArray(int i10) {
        return new zax[i10];
    }
}
