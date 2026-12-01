package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class hd0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        Bundle bundleM85350f = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                bundleM85350f = C17455a.m85350f(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzbtd(strM85360p, bundleM85350f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbtd[i10];
    }
}
