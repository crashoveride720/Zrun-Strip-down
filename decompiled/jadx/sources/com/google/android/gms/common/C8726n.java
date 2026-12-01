package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C8726n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        boolean zM85367w = false;
        long jM85339D = -1;
        String strM85360p = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 2) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 3) {
                jM85339D = C17455a.m85339D(parcel, iM85370z);
            } else if (iM85366v != 4) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new Feature(strM85360p, iM85337B, jM85339D, zM85367w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Feature[i10];
    }
}
