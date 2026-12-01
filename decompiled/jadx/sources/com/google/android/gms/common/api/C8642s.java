package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.api.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C8642s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        int iM85337B = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new Scope(iM85337B, strM85360p);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Scope[i10];
    }
}
